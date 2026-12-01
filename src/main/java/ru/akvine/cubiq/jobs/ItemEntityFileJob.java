package ru.akvine.cubiq.jobs;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.akvine.cubiq.enums.FileType;
import ru.akvine.cubiq.registry.FileProcessorRegistry;
import ru.akvine.cubiq.repositories.entities.ItemEntity;
import ru.akvine.cubiq.utils.FileUtils;
import ru.akvine.cubiq.utils.ReflectionUtils;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

@Component
@Slf4j
@ConditionalOnExpression("${items.load.from.file.enabled:false} or ${items.save.to.file.enabled:false}")
public class ItemEntityFileJob {
    private final FileProcessorRegistry fileProcessorRegistry;

    private final boolean itemsLoadFromFileEnabled;
    private final boolean itemsSaveToFileEnabled;
    private final Path filePath;
    private final FileType fileType;

    @Autowired
    public ItemEntityFileJob(FileProcessorRegistry fileProcessorRegistry,
                             @Value("${items.load.from.file.enabled}") boolean itemsLoadFromFileEnabled,
                             @Value("${items.save.to.file.enabled}") boolean itemsSaveToFileEnabled,
                             @Value("${items.file.path}") String itemsFilePath) {
        this.fileProcessorRegistry = fileProcessorRegistry;
        this.itemsLoadFromFileEnabled = itemsLoadFromFileEnabled;
        this.itemsSaveToFileEnabled = itemsSaveToFileEnabled;

        if ((itemsLoadFromFileEnabled || itemsSaveToFileEnabled) && StringUtils.isBlank(itemsFilePath)) {
            throw new IllegalArgumentException("[items.file.path] property can't be blank!");
        }

        this.filePath = Path.of(itemsFilePath);

        FileType type = FileUtils.detectType(filePath);
        if (type == null) {
            throw new IllegalArgumentException("[items.file.path] property contains unsupported by app extension");
        }
        this.fileType = type;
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
            fileProcessorRegistry.get(fileType).readAndProcess(filePath);
        } else {
            log.info("Load items from file disabled!");
        }
    }
}
