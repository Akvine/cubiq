package ru.akvine.cubiq.cli.handlers.state.storage;

import ru.akvine.cubiq.cli.annotations.CliComponent;
import ru.akvine.cubiq.enums.UserState;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@CliComponent
public class InMemoryStateStorage implements StateStorage {
    private final List<UserState> STATES = new CopyOnWriteArrayList<>();

    @Override
    public void add(UserState newState) {
        STATES.add(newState);
    }

    @Override
    public boolean hasState() {
        return !STATES.isEmpty();
    }

    @Override
    public UserState getCurrentState() {
        return STATES.getLast();
    }
}
