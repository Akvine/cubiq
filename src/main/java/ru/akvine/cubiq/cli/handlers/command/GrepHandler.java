package ru.akvine.cubiq.cli.handlers.command;

import lombok.RequiredArgsConstructor;
import ru.akvine.cubiq.cli.Payload;
import ru.akvine.cubiq.cli.annotations.CliComponent;
import ru.akvine.cubiq.enums.Command;
import ru.akvine.cubiq.models.ItemModel;
import ru.akvine.cubiq.services.ItemService;

import java.util.List;

@CliComponent
@RequiredArgsConstructor
public class GrepHandler extends AbstractCommandHandler<StringBuilder> {
    private final ItemService itemService;

    @Override
    public StringBuilder handle(Payload payload) {
        super.handle(payload);
        StringBuilder sb = new StringBuilder();

        String name = payload.getCommandArguments().getFirst();
        List<ItemModel> items = itemService.getAllByName(name);
        for (ItemModel item : items) {
            // TODO: возможно, стоит подумать над классом, который принимает ItemModel и возвращает StringBuilder
            sb.append("ID: ").append(item.getId()).append(" | ").append("Name: ").append(item.getName())
                    .append("\n");
        }

        return sb;
    }

    @Override
    public Command getByType() {
        return Command.GREP;
    }

    @Override
    public int minArgsCountRequired() {
        return 1;
    }
}
