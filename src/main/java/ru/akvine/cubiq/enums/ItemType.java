package ru.akvine.cubiq.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

@Getter
@AllArgsConstructor
public enum ItemType {
    CUSTOM("custom"),
    BASE("base");

    private final String value;

    public static ItemType safeFrom(String value) {
        if (StringUtils.isBlank(value)) {
            throw new IllegalArgumentException("value can't be blank!");
        }

        for (ItemType type : values()) {
            if (type.getValue().equalsIgnoreCase(value)) {
                return type;
            }
        }

        throw new IllegalArgumentException("Item type = [" + value + "] is not supported by app!");
    }
}
