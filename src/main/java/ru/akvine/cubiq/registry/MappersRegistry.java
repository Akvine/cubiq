package ru.akvine.cubiq.registry;

import ru.akvine.cubiq.mappers.FileEntityMapper;

import java.util.Map;

public class MappersRegistry extends Registry<String, FileEntityMapper<?, ?>> {
    public MappersRegistry(Map<String, FileEntityMapper<?, ?>> map) {
        super(map);
    }
}
