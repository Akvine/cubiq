package ru.akvine.cubiq.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.akvine.cubiq.cli.handlers.CommandHandler;
import ru.akvine.cubiq.enums.Command;
import ru.akvine.cubiq.registry.CommandHandlersRegistry;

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
}
