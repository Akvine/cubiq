package ru.akvine.cubiq.cli.handlers;

import ru.akvine.cubiq.enums.Command;

public interface CommandHandler<R> {
    R handle(String prompt);

    Command getByType();
}
