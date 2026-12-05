package ru.akvine.cubiq.cli.handlers.command;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.math.NumberUtils;
import ru.akvine.cubiq.cli.Payload;
import ru.akvine.cubiq.cli.annotations.CliComponent;
import ru.akvine.cubiq.enums.Command;
import ru.akvine.cubiq.models.ItemModel;
import ru.akvine.cubiq.services.ItemService;

import java.util.Collections;
import java.util.List;

@CliComponent
@RequiredArgsConstructor
public class GrepHandler extends AbstractCommandHandler<StringBuilder> {
    private final ItemService itemService;

    @Override
    public StringBuilder handle(Payload payload) {
        super.handle(payload);
        StringBuilder sb = new StringBuilder();

        String argument = payload.getCommandArguments().getFirst();

        Long id = null;
        if (NumberUtils.isCreatable(argument)) {
            id = Long.valueOf(argument);
        }

        List<ItemModel> items;
        if (id != null) {
            items = Collections.singletonList(itemService.getById(id));
        } else {
            items = itemService.getAllByName(argument);
        }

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
