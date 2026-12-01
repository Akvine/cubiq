package ru.akvine.cubiq.mappers;

import ru.akvine.cubiq.enums.EntityMappingErrorPolicy;
import ru.akvine.cubiq.enums.FileType;
import ru.akvine.cubiq.exceptions.EntityMappingException;

import java.util.Map;
import java.util.Set;
import java.util.function.Function;

public interface FileEntityMapper<A, E> {
    Map<Class<?>, Function<String, ?>> PARSERS = Map.of(
            Long.class, s -> s != null ? Long.parseLong(s) : 0L,
            long.class, s -> s != null ? Long.parseLong(s) : 0L,
            Integer.class, s -> s != null ? Integer.parseInt(s) : 0,
            int.class, s -> s != null ? Integer.parseInt(s) : 0,
            String.class, Function.identity(),
            Boolean.class, Boolean::parseBoolean,
            boolean.class, Boolean::parseBoolean,
            Double.class, s -> s != null ? Double.parseDouble(s) : 0D,
            double.class, s -> s != null ? Double.parseDouble(s) : 0D);

    E map(A arg) throws EntityMappingException;

    Set<String> ignoreFields();

    FileType getType();

    Class<E> getEntityClass();

    EntityMappingErrorPolicy getMappingErrorPolicy();

    default String getUniqueKey() {
        return getType().name() + "_" + getEntityClass().getSimpleName();
    }
}
