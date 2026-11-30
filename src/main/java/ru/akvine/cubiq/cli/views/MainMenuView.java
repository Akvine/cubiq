package ru.akvine.cubiq.cli.views;

import ru.akvine.cubiq.cli.annotations.CliComponent;
import ru.akvine.cubiq.enums.UserState;

import java.util.Set;

@CliComponent
public class MainMenuView extends AbstractView {
    @Override
    public String toResponse(Object arg) {
        super.check(arg);
        sb.append("Выберите действие из меню: ").append(NEW_LINE);
        return sb.toString();
    }

    @Override
    public Set<Class<?>> getSupportsOnly() {
        return Set.of();
    }

    @Override
    public UserState getState() {
        return UserState.MAIN_MENU;
    }
}
