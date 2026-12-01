package ru.akvine.cubiq.utils;

import lombok.experimental.UtilityClass;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@UtilityClass
public class ReflectionUtils {
    public List<String> getFieldNames(Class<?> clazz) {
        List<String> fieldNames = new ArrayList<>();

        while (clazz != null && clazz != Object.class) {
            for (Field field : clazz.getDeclaredFields()) {
                fieldNames.add(field.getName());
            }

            clazz = clazz.getSuperclass();
        }

        return fieldNames;
    }

    public List<Field> getFields(Class<?> clazz) {
        return List.of(clazz.getDeclaredFields());
    }
}
