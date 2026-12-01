package ru.akvine.cubiq.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

import java.util.Locale;
import java.util.Set;

@AllArgsConstructor
@Getter
public enum FileType {
    CSV(Set.of("csv"), ';'),
    TXT(Set.of("txt"), ';');

    private final Set<String> extensions;
    private final char defaultColumnsDelimiter;

    public static FileType safeValueFrom(String extension) {
        if (StringUtils.isBlank(extension)) {
            throw new IllegalArgumentException("Extension can't be blank!");
        }

        for (FileType type : values()) {
            if (type.getExtensions().contains(extension.toLowerCase(Locale.ROOT))) {
                return type;
            }
        }

        throw new IllegalArgumentException("Extension [" + extension + "] is not supported by app!");
    }
}
