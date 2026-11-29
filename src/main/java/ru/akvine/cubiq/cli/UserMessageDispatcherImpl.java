package ru.akvine.cubiq.cli;

import lombok.AllArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import ru.akvine.cubiq.enums.Command;
import ru.akvine.cubiq.facades.CommandHandlersFacade;

@Component
@AllArgsConstructor
@ConditionalOnProperty(name = "cli.enabled", havingValue = "true")
public class UserMessageDispatcherImpl implements UserMessageDispatcher {
    private final CommandHandlersFacade facade;

    @Override
    public String doDispatch(String prompt) {
        Command command = Command.safeFrom(prompt);
        return facade.get(command).handle(prompt);
    }
}
