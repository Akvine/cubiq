package ru.akvine.cubiq.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

import java.util.Locale;
import java.util.Set;

@Getter
@AllArgsConstructor
public enum Command {
    HELP(Set.of(
            "/help", "help"
    ), "help.code", "Показать список доступных команд"),
    LIST(Set.of(
            "/list", "list"
    ), "list.code", "Показать список элементов"),
    EXIT(Set.of(
            "/exit", "exit", "ex"
    ), "exit.code", "Выйти из приложения"),
    CALCULATE(Set.of(
            "/calc", "calc", "calculate", "/calculate"
    ), "calculate.code", "Расчитать необходимое кол-во ресурсов");

    private final Set<String> values;
    private final String descriptionCode;
    private final String description;

    public static Command safeFrom(String value) {
        if (StringUtils.isBlank(value)) {
            throw new IllegalArgumentException("Command can't be blank!");
        }

        for (Command command : values()) {
            if (command.getValues().contains(value.toLowerCase(Locale.ROOT))) {
                return command;
            }
        }


        throw new IllegalArgumentException("Command = [" + value + "] is not supported by app!");
    }
}
