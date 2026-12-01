package ru.akvine.cubiq.readers;

import ru.akvine.cubiq.enums.FileType;

import java.nio.file.Path;

public interface FileProcessor {
    // TODO: не нравится мне этот And, как будто более чем одна ответственность у метода.
    //  Подумать в сторону батчевой выгрузки наружу
    void readAndProcess(Path path);

    FileType getType();
}
