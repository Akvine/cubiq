package ru.akvine.cubiq.cli.handlers;

import ru.akvine.cubiq.enums.Command;

public interface CommandHandler {
    String handle(String prompt);

    Command getByType();
}
