package ru.akvine.cubiq.models;

import lombok.Data;
import lombok.experimental.Accessors;
import ru.akvine.cubiq.enums.ItemType;
import ru.akvine.cubiq.repositories.entities.ItemEntity;

import java.math.BigDecimal;
import java.util.Map;

@Data
@Accessors(chain = true)
public class ItemModel {
    private Long id;
    private String name;
    private ItemType itemType;
    private boolean existsInMinecraft;
    private Map<Long, BigDecimal> links;

    public ItemModel(ItemEntity entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.itemType = entity.getItemType();
        this.links = entity.getLinks();
        this.existsInMinecraft = entity.isExistsInMinecraft();
    }

}
