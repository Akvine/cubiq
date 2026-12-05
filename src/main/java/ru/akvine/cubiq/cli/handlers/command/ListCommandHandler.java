package ru.akvine.cubiq.cli.handlers.command;

import lombok.AllArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import ru.akvine.cubiq.cli.Payload;
import ru.akvine.cubiq.cli.annotations.CliComponent;
import ru.akvine.cubiq.enums.Command;
import ru.akvine.cubiq.repositories.ItemRepository;
import ru.akvine.cubiq.repositories.entities.ItemEntity;

import java.util.List;

@CliComponent
@AllArgsConstructor
public class ListCommandHandler extends AbstractCommandHandler<String> {
    private final ItemRepository itemRepository;

    private static final String NEW_LINE = "\n";

    @Override
    public String handle(Payload payload) {
        StringBuilder sb = new StringBuilder();

        List<ItemEntity> items = itemRepository.findAll();
        if (CollectionUtils.isEmpty(items)) {
            return "Нет ни одного предмета";
        }

        int lastElementIndex = items.size() - 1;
        for (int i = 0; i < items.size(); ++i) {
            sb.append(items.get(i).getId()).append("|").append(items.get(i).getName());
            if (i != lastElementIndex) {
                sb.append(NEW_LINE);
            }
        }

        return sb.toString();
    }

    @Override
    public Command getByType() {
        return Command.LIST;
    }
}
