package ru.akvine.cubiq.cli.handlers.state;

import ru.akvine.cubiq.enums.UserState;

public interface StateHandler {
    String handle(String userPrompt);

    UserState getState();
}
