package ru.akvine.cubiq.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.akvine.cubiq.enums.ItemType;
import ru.akvine.cubiq.models.ItemModel;
import ru.akvine.cubiq.services.CalculatorService;
import ru.akvine.cubiq.services.ItemService;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RecursiveCalculatorService implements CalculatorService {
    private final ItemService itemService;

    @Override
    public Map<Long, Integer> calculate(Long id) {
        ItemModel item = itemService.getById(id);
        if (ItemType.BASE == item.getItemType()) {
            return Map.of(id, 1);
        }

        Map<Long, Integer> result = new HashMap<>();

        for (Map.Entry<Long, Integer> entry : item.getLinks().entrySet()) {
            Long linkedId = entry.getKey();
            Integer quantity = entry.getValue();

            Map<Long, Integer> nestedItems = calculate(linkedId);
            nestedItems.forEach((baseId, baseQuantity) ->
                    result.merge(
                            baseId,
                            baseQuantity * quantity,
                            Integer::sum
                    )
            );
        }

        return result;
    }
}
