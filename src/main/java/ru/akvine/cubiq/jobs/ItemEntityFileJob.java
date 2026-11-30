package ru.akvine.cubiq.jobs;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.akvine.cubiq.enums.ItemType;
import ru.akvine.cubiq.exceptions.LoadCsvFileException;
import ru.akvine.cubiq.repositories.ItemRepository;
import ru.akvine.cubiq.repositories.entities.ItemEntity;
import ru.akvine.cubiq.utils.ReflectionUtils;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Reader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@Slf4j
@ConditionalOnExpression("${items.load.from.file.enabled:false} or ${items.save.to.file.enabled:false}")
public class ItemEntityFileJob {
    private final ItemRepository itemRepository;

    private final boolean itemsLoadFromFileEnabled;
    private final boolean itemsSaveToFileEnabled;
    private final Path filePath;

    @Autowired
    public ItemEntityFileJob(ItemRepository itemRepository,
                             @Value("${items.load.from.file.enabled}") boolean itemsLoadFromFileEnabled,
                             @Value("${items.save.to.file.enabled}") boolean itemsSaveToFileEnabled,
                             @Value("${items.file.path}") String itemsFilePath) {
        this.itemRepository = itemRepository;
        this.itemsLoadFromFileEnabled = itemsLoadFromFileEnabled;
        this.itemsSaveToFileEnabled = itemsSaveToFileEnabled;

        if ((itemsLoadFromFileEnabled || itemsSaveToFileEnabled) && StringUtils.isBlank(itemsFilePath)) {
            throw new IllegalArgumentException("[items.file.path] property can't be blank!");
        }

        this.filePath = Path.of(itemsFilePath);
    }

    @PostConstruct
    public void init() throws IOException {
        if (Files.notExists(filePath)) {
            try (BufferedWriter writer = Files.newBufferedWriter(
                    filePath,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE_NEW
            )) {
                writer.write(String.join(";", ReflectionUtils.getFieldNames(ItemEntity.class)));
                writer.newLine();
            }
        }
    }

    @EventListener(ApplicationReadyEvent.class)
    @Order(Ordered.HIGHEST_PRECEDENCE)
    public void load() {
        // Загружаем данные в ApplicationReadyEvent, чтобы гарантированно все прокси уже были навешаны
        if (itemsLoadFromFileEnabled) {
            try (Reader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8);
                 CSVParser parser = CSVFormat.DEFAULT.builder()
                         .setHeader()
                         .setDelimiter(";")
                         .setSkipHeaderRecord(true)
                         .get()
                         .parse(reader)) {
                for (CSVRecord record : parser) {
                    ItemEntity item = new ItemEntity();

                    // TODO: подумать насчет маппера отдельного для всех новых полей, чтоб не нужно было еще и тут добавлять
                    // Каждый раз, когда подгружаем в оперативную память - нужно занулять ID, чтоб ItemRepository сам его присвоил
                    item.setName(record.get("name"));
                    item.setItemType(ItemType.safeFrom(record.get("itemType")));
                    item.setExistsInMinecraft(Boolean.parseBoolean(record.get("existsInMinecraft")));

                    String linksRaw = record.get("links");
                    if (StringUtils.isNotBlank(linksRaw)) {
                        item.setLinks(transform(linksRaw));
                    } else {
                        item.setLinks(new HashMap<>());
                    }

                    itemRepository.save(item);
                }
            } catch (IOException exception) {
                String errorMessage = "Error while load csv file in " + getClass().getSimpleName() + ". Error: " + exception.getMessage();
                throw new LoadCsvFileException(errorMessage, exception);
            }
        } else {
            log.info("Load items from csv file disabled!");
        }
    }

    private Map<Long, BigDecimal> transform(String linksRaw) {
        return Arrays.stream(linksRaw.split(","))
                .map(String::trim)
                .map(entry -> entry.split(":"))
                .collect(Collectors.toMap(
                        entry -> Long.parseLong(entry[0].trim()),
                        entry -> new BigDecimal(entry[1].trim())
                ));
    }
}
