package ru.akvine.cubiq.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.akvine.cubiq.cli.handlers.command.CommandHandler;
import ru.akvine.cubiq.cli.handlers.state.StateHandler;
import ru.akvine.cubiq.cli.views.View;
import ru.akvine.cubiq.enums.Command;
import ru.akvine.cubiq.enums.UserState;
import ru.akvine.cubiq.registry.CommandHandlersRegistry;
import ru.akvine.cubiq.registry.StateHandlersRegistry;
import ru.akvine.cubiq.registry.ViewsRegistry;

import java.util.List;
import java.util.Map;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

@Configuration
public class RegistryConfig {

    @Bean
    public CommandHandlersRegistry commandHandlersFacade(List<CommandHandler<?>> handlers) {
        Map<Command, CommandHandler<?>> commandHandlers =
                handlers.stream().collect(toMap(CommandHandler::getByType, identity()));
        return new CommandHandlersRegistry(commandHandlers);
    }

    @Bean
    public ViewsRegistry viewsRegistry(List<View> views) {
        Map<UserState, View> viewsMap =
                views.stream().collect(toMap(View::getState, identity()));
        return new ViewsRegistry(viewsMap);
    }

    @Bean
    public StateHandlersRegistry stateHandlersRegistry(List<StateHandler> handlers) {
        Map<UserState, StateHandler> handlersMap =
                handlers.stream().collect(toMap(StateHandler::getState, identity()));
        return new StateHandlersRegistry(handlersMap);
    }
}
