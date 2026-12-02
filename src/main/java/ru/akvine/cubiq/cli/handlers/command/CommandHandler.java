package ru.akvine.cubiq.cli.handlers.command;

import ru.akvine.cubiq.enums.Command;

public interface CommandHandler<R> {
    R handle(String[] args);

    Command getByType();
}
