package ru.akvine.cubiq.readers;

import lombok.RequiredArgsConstructor;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import ru.akvine.cubiq.cli.annotations.CliComponent;
import ru.akvine.cubiq.enums.FileType;
import ru.akvine.cubiq.exceptions.LoadCsvFileException;
import ru.akvine.cubiq.mappers.FileEntityMapper;
import ru.akvine.cubiq.registry.MappersRegistry;
import ru.akvine.cubiq.repositories.ItemRepository;
import ru.akvine.cubiq.repositories.entities.ItemEntity;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

@CliComponent
@RequiredArgsConstructor
public class CsvProcessorStrategy implements FileProcessor {
    private final MappersRegistry mappers;
    private final ItemRepository itemRepository;

    @Override
    public void readAndProcess(Path path) {
        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8);
             CSVParser parser = CSVFormat.DEFAULT.builder()
                     .setHeader()
                     .setDelimiter(getType().getDefaultColumnsDelimiter())
                     .setSkipHeaderRecord(true)
                     .get()
                     .parse(reader)) {

            FileEntityMapper<CSVRecord, ItemEntity> mapper =
                    (FileEntityMapper<CSVRecord, ItemEntity>)
                            mappers.get(getType().name() + "_"  + ItemEntity.class.getSimpleName());
            for (CSVRecord record : parser) {
                itemRepository.save(mapper.map(record));
            }
        } catch (IOException exception) {
            String errorMessage = "Error while load csv file in " + getClass().getSimpleName() + ". Error: " + exception.getMessage();
            throw new LoadCsvFileException(errorMessage, exception);
        }
    }

    @Override
    public FileType getType() {
        return FileType.CSV;
    }
}
