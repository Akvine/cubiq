package ru.akvine.cubiq.cli;

import lombok.RequiredArgsConstructor;
import ru.akvine.cubiq.cli.annotations.CliComponent;
import ru.akvine.cubiq.enums.Command;
import ru.akvine.cubiq.registry.CommandHandlersRegistry;

@CliComponent
@RequiredArgsConstructor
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
