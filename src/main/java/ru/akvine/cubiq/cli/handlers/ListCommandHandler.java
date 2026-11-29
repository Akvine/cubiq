package ru.akvine.cubiq.cli.handlers;

import lombok.AllArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import ru.akvine.cubiq.enums.Command;
import ru.akvine.cubiq.repositories.ItemRepository;
import ru.akvine.cubiq.repositories.entities.ItemEntity;

import java.util.List;

@Component
@ConditionalOnProperty(name = "cli.enabled", havingValue = "true")
@AllArgsConstructor
public class ListCommandHandler implements CommandHandler<String> {
    private final ItemRepository itemRepository;

    private static final String NEW_LINE = "\n";

    @Override
    public String handle(String prompt) {
        StringBuilder sb = new StringBuilder();

        List<ItemEntity> items = itemRepository.findAll();
        if (CollectionUtils.isEmpty(items)) {
            return "Нет ни одного Item";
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
