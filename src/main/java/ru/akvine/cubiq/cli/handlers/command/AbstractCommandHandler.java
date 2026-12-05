package ru.akvine.cubiq.cli.handlers.command;

import jakarta.annotation.Nullable;
import org.apache.commons.collections4.CollectionUtils;
import ru.akvine.cubiq.cli.Payload;

public abstract class AbstractCommandHandler<R> implements CommandHandler<R> {

    /**
     * Валидационный метод по проверке необходимого кол-ва аргументов для команды.
     * Если валидация пройдена - возвращает null
     * @param payload
     * @return null
     */
    @Override
    @Nullable
    public R handle(Payload payload) {
        if (minArgsCountRequired() > 0) {
            if (CollectionUtils.isEmpty(payload.getCommandArguments()) || (!payload.getCommandArguments().isEmpty() && payload.getCommandArguments().size() < minArgsCountRequired())) {
                String errorMessage = String.format("For command [%s] required min args count = [%s]. Input command with args",
                        getByType(), minArgsCountRequired());
                throw new IllegalArgumentException(errorMessage);
            }
        }

        return null;
    }
}
