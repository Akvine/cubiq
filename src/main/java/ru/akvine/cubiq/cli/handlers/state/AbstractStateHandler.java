package ru.akvine.cubiq.cli.handlers.state;

import lombok.RequiredArgsConstructor;
import ru.akvine.cubiq.registry.ViewsRegistry;

@RequiredArgsConstructor
public abstract class AbstractStateHandler implements StateHandler {
    protected final ViewsRegistry views;

    protected final String toResponse(Object result) {
        return views.get(getState()).toResponse(result);
    }
}
