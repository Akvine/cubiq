package ru.akvine.cubiq.registry;

import ru.akvine.cubiq.cli.views.View;
import ru.akvine.cubiq.enums.UserState;

import java.util.Map;

public class ViewsRegistry extends Registry<UserState, View> {
    public ViewsRegistry(Map<UserState, View> map) {
        super(map);
    }
}
