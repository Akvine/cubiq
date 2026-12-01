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
import java.util.ArrayList;
import java.util.List;

@CliComponent
@RequiredArgsConstructor
public class CsvProcessorStrategy implements FileProcessor<ItemEntity> {
    private final MappersRegistry mappers;

    @Override
    public List<ItemEntity> read(Path path, int startPosition, int limit) {
        List<ItemEntity> result = new ArrayList<>(limit);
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

            int position = 0;
            for (CSVRecord record : parser) {

                position++;

                if (position < startPosition) {
                    continue;
                }

                if (position > startPosition + limit) {
                    break;
                }

                result.add(mapper.map(record));
            }

            return result;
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
