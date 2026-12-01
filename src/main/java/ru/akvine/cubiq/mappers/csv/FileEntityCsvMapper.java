package ru.akvine.cubiq.mappers.csv;

import org.apache.commons.csv.CSVRecord;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import ru.akvine.cubiq.enums.EntityMappingErrorPolicy;
import ru.akvine.cubiq.exceptions.EntityMappingException;
import ru.akvine.cubiq.mappers.FileEntityMapper;
import ru.akvine.cubiq.utils.ReflectionUtils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.List;
import java.util.function.Function;

public abstract class FileEntityCsvMapper<E> implements FileEntityMapper<CSVRecord, E> {
    private static final String SETTER_METHOD_NAME_PREFIX = "set";
    private String baseErrorMappingMessage;

    public FileEntityCsvMapper() {
        if (getMappingErrorPolicy() == EntityMappingErrorPolicy.THROW_ERROR) {
            baseErrorMappingMessage = "Error while mapping for class [" + getEntityClass().getSimpleName() + "]. Details: ";
        }
    }

    @Override
    public E map(CSVRecord record) {
        List<Field> entityFields = ReflectionUtils.getFields(getEntityClass()).stream()
                .map(field -> {
                    field.setAccessible(true);
                    return field;
                })
                .filter(field -> !ignoreFields().contains(field.getName()))
                .toList();
        Class<E> entityClass = getEntityClass();

        E entity = BeanUtils.instantiateClass(entityClass);

        for (Field field : entityFields) {
            String setterName = SETTER_METHOD_NAME_PREFIX + StringUtils.capitalize(field.getName());


            Method setter = org.springframework.util.ReflectionUtils.findMethod(
                    entityClass,
                    setterName,
                    field.getType()
            );

            if (setter == null || !Modifier.isPublic(setter.getModifiers())) {
                if (getMappingErrorPolicy() == EntityMappingErrorPolicy.IGNORE) {
                    continue;
                }

                throw new EntityMappingException(baseErrorMappingMessage + "has no public setter for field = [" + field + "]");
            }

            if (!record.isMapped(field.getName())) {
                if (getMappingErrorPolicy() == EntityMappingErrorPolicy.IGNORE) {
                    continue;
                }

                throw new EntityMappingException(baseErrorMappingMessage + "has no mapping column in csv file for field = [" + field + "]");
            }

            Object value = parseValue(
                    record.get(field.getName()),
                    setter.getParameterTypes()[0]
            );


            org.springframework.util.ReflectionUtils.invokeMethod(setter, entity, value);
        }

        return entity;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private Object parseValue(String value, Class<?> targetType) {
        if (value == null) {
            return null;
        }

        if (targetType.isEnum()) {
            return !value.isBlank()
                    ? Enum.valueOf((Class<? extends Enum>) targetType, value)
                    : null;
        }

        Function<String, ?> parser = PARSERS.get(targetType);

        if (parser == null) {
            throw new IllegalArgumentException(
                    "Unsupported field type: " + targetType.getName()
            );
        }

        return parser.apply(value);
    }
}
