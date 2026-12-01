package ru.akvine.cubiq.utils;

import jakarta.annotation.Nullable;
import lombok.experimental.UtilityClass;
import org.apache.commons.lang3.StringUtils;
import ru.akvine.cubiq.enums.FileType;

import java.nio.file.Path;

@UtilityClass
public class FileUtils {
    @Nullable
    public String getExtensionAfterDot(Path path) {
        String fileName = path.getFileName().toString();
        int dotIndex = fileName.lastIndexOf('.');

        if (dotIndex <= 0 || dotIndex == fileName.length() - 1) {
            return null;
        }

        return fileName.substring(dotIndex + 1);
    }

    @Nullable
    public FileType detectType(Path path) {
        String extension = getExtensionAfterDot(path);
        if (StringUtils.isBlank(extension)) {
            return null;
        }

        try {
            return FileType.safeValueFrom(extension);
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }
}
