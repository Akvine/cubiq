package ru.akvine.cubiq.repositories.entities;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import ru.akvine.cubiq.enums.ItemType;

import java.math.BigDecimal;
import java.util.Map;

@Setter
@Getter
@Accessors(chain = true)
public class ItemEntity {
    private Long id;
    private String name;
    private ItemType itemType;
    private Map<Long, BigDecimal> links;
    private boolean existsInMinecraft;
}
