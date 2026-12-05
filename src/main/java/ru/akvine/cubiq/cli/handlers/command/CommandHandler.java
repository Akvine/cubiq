package ru.akvine.cubiq.cli.handlers.command;

import ru.akvine.cubiq.cli.Payload;
import ru.akvine.cubiq.enums.Command;

public interface CommandHandler<R> {
    R handle(Payload payload);

    Command getByType();

    default int minArgsCountRequired() {
        return 0;
    }
}
