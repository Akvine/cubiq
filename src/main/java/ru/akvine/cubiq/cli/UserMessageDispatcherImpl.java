package ru.akvine.cubiq.cli;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import ru.akvine.cubiq.cli.annotations.CliComponent;
import ru.akvine.cubiq.cli.handlers.state.storage.StateStorage;
import ru.akvine.cubiq.enums.Command;
import ru.akvine.cubiq.enums.UserState;
import ru.akvine.cubiq.registry.CommandHandlersRegistry;
import ru.akvine.cubiq.registry.StateHandlersRegistry;

import java.util.Arrays;
import java.util.List;

@CliComponent
@RequiredArgsConstructor
public class UserMessageDispatcherImpl implements UserMessageDispatcher {
    private final CommandHandlersRegistry facade;
    private final StateStorage stateStorage;
    private final StateHandlersRegistry stateHandlersRegistry;

    private static final String ARGS_WHITESPACE_DELIMITER = " ";
    private static final int COMMAND_INDEX = 0;

    @Override
    public String doDispatch(String userInput) {
        Payload payload = new Payload(userInput);

        if (isCommand(userInput)) {
            Command command;
            String[] commandWithArgs = userInput.split(ARGS_WHITESPACE_DELIMITER);
            try {
                command = Command.safeFrom(commandWithArgs[COMMAND_INDEX]);
            } catch (IllegalArgumentException exception) {
                return "Неизвестная команда, попробуйте еще раз";
            }

            List<String> arguments = Arrays.asList(commandWithArgs).subList(1, commandWithArgs.length);
            payload.setCommandArguments(arguments);
            return facade.get(command).handle(payload).toString();
        }

        if (!stateStorage.hasState()) {
            stateStorage.add(UserState.MAIN_MENU);
        }

        return stateHandlersRegistry.get(stateStorage.getCurrentState()).handle(userInput);
    }

    private boolean isCommand(String userInput) {
        return StringUtils.isNotBlank(userInput) && userInput.startsWith("/");
    }
}
