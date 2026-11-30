package ru.akvine.cubiq.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.akvine.cubiq.enums.ItemType;
import ru.akvine.cubiq.models.ItemModel;
import ru.akvine.cubiq.services.CalculatorService;
import ru.akvine.cubiq.services.ItemService;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RecursiveCalculatorService implements CalculatorService {
    private final ItemService itemService;

    @Override
    public Map<Long, BigDecimal> calculate(Long id) {
        ItemModel item = itemService.getById(id);

        if (ItemType.BASE == item.getItemType()) {
            return Map.of(id, BigDecimal.ONE);
        }

        Map<Long, BigDecimal> result = new HashMap<>();

        for (Map.Entry<Long, BigDecimal> entry : item.getLinks().entrySet()) {
            Long linkedId = entry.getKey();
            BigDecimal quantity = entry.getValue();

            Map<Long, BigDecimal> nestedItems = calculate(linkedId);
            nestedItems.forEach((baseId, baseQuantity) ->
                    result.merge(
                            baseId,
                            baseQuantity.multiply(quantity),
                            BigDecimal::add
                    )
            );
        }

        return result;
    }
}
