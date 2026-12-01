package ru.akvine.cubiq.registry;

import ru.akvine.cubiq.enums.FileType;
import ru.akvine.cubiq.readers.FileProcessor;

import java.util.Map;

public class FileProcessorRegistry extends Registry<FileType, FileProcessor<?>> {
    public FileProcessorRegistry(Map<FileType, FileProcessor<?>> map) {
        super(map);
    }
}
