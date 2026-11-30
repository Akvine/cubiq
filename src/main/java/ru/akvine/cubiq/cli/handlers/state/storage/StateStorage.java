package ru.akvine.cubiq.cli.handlers.state.storage;

import ru.akvine.cubiq.enums.UserState;

public interface StateStorage {
    void add(UserState newState);

    boolean hasState();

    UserState getCurrentState();
}
