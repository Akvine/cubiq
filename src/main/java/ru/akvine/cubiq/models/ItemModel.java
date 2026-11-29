package ru.akvine.cubiq.models;

import lombok.Data;
import lombok.experimental.Accessors;
import org.apache.commons.collections4.MapUtils;
import ru.akvine.cubiq.enums.ItemType;
import ru.akvine.cubiq.repositories.entities.ItemEntity;

import java.util.Map;

@Data
@Accessors(chain = true)
public class ItemModel {
    private Long id;
    private String name;
    private ItemType itemType;
    private boolean existsInMinecraft;
    private Map<Long, Integer> links;

    public ItemModel(ItemEntity entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.itemType = entity.getItemType();
        this.links = entity.getLinks();

        if (itemType == ItemType.BASE && !MapUtils.isEmpty(links)) {
            throw new IllegalStateException("Item with type [BASE] can't have links on another items. Item problem id: " + id + ", name: " + name);
        }

        this.existsInMinecraft = entity.isExistsInMinecraft();
    }

}
