package ru.akvine.cubiq.cli.handlers.command;

import ru.akvine.cubiq.cli.Payload;
import ru.akvine.cubiq.cli.annotations.CliComponent;
import ru.akvine.cubiq.enums.Command;

@CliComponent
public class HelpHandler extends AbstractCommandHandler<String> {
    @Override
    public String handle(Payload payload) {
        StringBuilder sb = new StringBuilder("Доступные команды:\n");

        for (Command command : Command.values()) {
            sb.append(String.join(", ", command.getValues()))
                    .append(" — ")
                    .append(command.getDescription())
                    .append("\n");
        }

        return sb.toString();
    }

    @Override
    public Command getByType() {
        return Command.HELP;
    }
}
