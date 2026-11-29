package ru.akvine.cubiq.cli;

import lombok.AllArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import ru.akvine.cubiq.enums.Command;

import java.util.Scanner;

@Component
@ConditionalOnProperty(name = "cli.enabled", havingValue = "true")
@AllArgsConstructor
public class CliEntryPoint implements EntryPoint {
    private final Scanner scanner = new Scanner(System.in);
    private final UserMessageDispatcher dispatcher;

    @EventListener(ApplicationReadyEvent.class)
    public void run() {
        while (true) {
            String prompt = scanner.nextLine();
            if (Command.EXIT.getValues().contains(prompt)) {
                break;
            }

            System.out.println(dispatcher.doDispatch(prompt));
        }
    }
}
