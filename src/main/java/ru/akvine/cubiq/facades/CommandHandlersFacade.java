package ru.akvine.cubiq.facades;


import ru.akvine.cubiq.cli.handlers.CommandHandler;
import ru.akvine.cubiq.enums.Command;

import java.util.Map;

public class CommandHandlersFacade extends Facade<Command, CommandHandler<?>> {
    public CommandHandlersFacade(Map<Command, CommandHandler<?>> map) {
        super(map);
    }
}
