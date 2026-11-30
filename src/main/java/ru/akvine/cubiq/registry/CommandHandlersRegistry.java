package ru.akvine.cubiq.registry;


import ru.akvine.cubiq.cli.handlers.command.CommandHandler;
import ru.akvine.cubiq.enums.Command;

import java.util.Map;

public class CommandHandlersRegistry extends Registry<Command, CommandHandler<?>> {
    public CommandHandlersRegistry(Map<Command, CommandHandler<?>> map) {
        super(map);
    }
}
