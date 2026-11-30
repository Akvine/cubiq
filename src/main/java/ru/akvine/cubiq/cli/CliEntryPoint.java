package ru.akvine.cubiq.cli;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import ru.akvine.cubiq.cli.annotations.CliComponent;
import ru.akvine.cubiq.cli.views.MainMenuView;
import ru.akvine.cubiq.enums.Command;

import java.util.Scanner;

@CliComponent
@RequiredArgsConstructor
public class CliEntryPoint implements EntryPoint {
    private final Scanner scanner = new Scanner(System.in);
    private final UserMessageDispatcher dispatcher;
    private final MainMenuView mainMenuView;

    @EventListener(ApplicationReadyEvent.class)
    public void run() {
        printMainMenu();
        while (true) {
            String prompt = scanner.nextLine();
            if (Command.EXIT.getValues().contains(prompt)) {
                break;
            }

            System.out.println(dispatcher.doDispatch(prompt));
        }
    }

    private void printMainMenu() {
        System.out.println(mainMenuView.toResponse(null));
    }
}
