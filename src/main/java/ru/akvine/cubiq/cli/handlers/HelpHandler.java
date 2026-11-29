package ru.akvine.cubiq.cli.handlers;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import ru.akvine.cubiq.enums.Command;

@Component
@ConditionalOnProperty(name = "cli.enabled", havingValue = "true")
public class HelpHandler implements CommandHandler<String> {
    @Override
    public String handle(String prompt) {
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
