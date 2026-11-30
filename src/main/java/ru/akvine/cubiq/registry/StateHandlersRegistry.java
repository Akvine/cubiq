package ru.akvine.cubiq.registry;

import ru.akvine.cubiq.cli.handlers.state.StateHandler;
import ru.akvine.cubiq.enums.UserState;

import java.util.Map;

public class StateHandlersRegistry extends Registry<UserState, StateHandler> {
    public StateHandlersRegistry(Map<UserState, StateHandler> map) {
        super(map);
    }
}
