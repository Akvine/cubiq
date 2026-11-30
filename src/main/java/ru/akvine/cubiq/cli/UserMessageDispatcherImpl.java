package ru.akvine.cubiq.cli;

import lombok.AllArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import ru.akvine.cubiq.enums.Command;
import ru.akvine.cubiq.registry.CommandHandlersRegistry;

@Component
@AllArgsConstructor
@ConditionalOnProperty(name = "cli.enabled", havingValue = "true")
public class UserMessageDispatcherImpl implements UserMessageDispatcher {
    private final CommandHandlersRegistry facade;

    @Override
    public String doDispatch(String prompt) {
        Command command;
        try {
            command = Command.safeFrom(prompt.split(" ")[0]);
        } catch (IllegalArgumentException exception) {
            return "Неизвестная команда, попробуйте еще раз";
        }

        return facade.get(command).handle(prompt).toString();
    }
}
