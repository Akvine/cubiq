package ru.akvine.cubiq.mappers.csv;

import org.apache.commons.csv.CSVRecord;
import org.apache.commons.lang3.StringUtils;
import ru.akvine.cubiq.cli.annotations.CliComponent;
import ru.akvine.cubiq.enums.EntityMappingErrorPolicy;
import ru.akvine.cubiq.enums.FileType;
import ru.akvine.cubiq.enums.ItemType;
import ru.akvine.cubiq.repositories.entities.ItemEntity;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@CliComponent
public class ItemEntityCsvMapper extends FileEntityCsvMapper<ItemEntity> {

    @Override
    public ItemEntity map(CSVRecord record) {
        ItemEntity entity = super.map(record);

        String linksRaw = record.get("links");
        entity.setItemType(ItemType.BASE);
        if (!StringUtils.isBlank(linksRaw)) {
            entity.setLinks(transform(linksRaw));
            entity.setItemType(ItemType.CUSTOM);
        }

        return entity;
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

    @Override
    public Set<String> ignoreFields() {
        // links игнорируем, т.к. тут его нужно самостоятельно маппить в map.
        // Базовый маппер не должен знать о деталях маппинга сторонних сущностейй
        return Set.of("links", "itemType");
    }

    @Override
    public FileType getType() {
        return FileType.CSV;
    }

    @Override
    public Class<ItemEntity> getEntityClass() {
        return ItemEntity.class;
    }

    @Override
    public EntityMappingErrorPolicy getMappingErrorPolicy() {
        return EntityMappingErrorPolicy.THROW_ERROR;
    }
}
