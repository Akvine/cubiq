package ru.akvine.cubiq.cli.handlers.state;

import ru.akvine.cubiq.cli.annotations.CliComponent;
import ru.akvine.cubiq.enums.UserState;
import ru.akvine.cubiq.registry.ViewsRegistry;

@CliComponent
public class MainMenuStateHandler extends AbstractStateHandler {
    public MainMenuStateHandler(ViewsRegistry views) {
        super(views);
    }

    @Override
    public String handle(String userPrompt) {
        return toResponse(userPrompt);
    }

    @Override
    public UserState getState() {
        return UserState.MAIN_MENU;
    }
}
