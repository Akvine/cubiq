package ru.akvine.cubiq.readers;

import ru.akvine.cubiq.enums.FileType;

import java.nio.file.Path;
import java.util.List;

public interface FileProcessor<E> {
    List<E> read(Path path, int startPosition, int limit);

    FileType getType();
}
