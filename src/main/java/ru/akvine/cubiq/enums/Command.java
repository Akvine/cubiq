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
            "/help", "/hp"
    ), "help.code", "Показать список доступных команд"),
    LIST(Set.of(
            "/list", "/ls"
    ), "list.code", "Показать список элементов"),
    EXIT(Set.of(
            "/exit", "/ex"
    ), "exit.code", "Выйти из приложения"),
    CALCULATE(Set.of(
            "/calc", "/calculate"
    ), "calculate.code", "Расчитать необходимое кол-во ресурсов"),
    GREP(Set.of(
            "/grep", "/gr"
    ),
            "grep.code",
            "Найти предметы из списка по введенному пользователем тексту");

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


    @Override
    public String toString() {
        return "/" + super.toString().toLowerCase(Locale.ROOT);
    }
}
