package ru.akvine.cubiq.cli.handlers;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import ru.akvine.cubiq.enums.Command;
import ru.akvine.cubiq.models.ItemModel;
import ru.akvine.cubiq.services.CalculatorService;
import ru.akvine.cubiq.services.ItemService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@ConditionalOnProperty(name = "cli.enabled", havingValue = "true")
@RequiredArgsConstructor
public class CalculateCommandHandler implements CommandHandler<String> {
    private final CalculatorService calculatorService;
    private final ItemService itemService;

    @Override
    public String handle(String prompt) {
        Map<Long, BigDecimal> result = calculatorService.calculate(Long.valueOf(prompt.split(" ")[1]));
        List<ItemModel> items = itemService.getAll(result.keySet());
        return toString(convertToNames(result, items));
    }

    private Map<String, BigDecimal> convertToNames(
            Map<Long, BigDecimal> result,
            List<ItemModel> items
    ) {
        Map<Long, String> names = items.stream()
                .collect(Collectors.toMap(
                        ItemModel::getId,
                        ItemModel::getName
                ));

        return result.entrySet().stream()
                .collect(Collectors.toMap(
                        entry -> names.get(entry.getKey()),
                        Map.Entry::getValue
                ));
    }

    private String toString(Map<String, BigDecimal> map) {
        return map.entrySet().stream()
                .map(entry -> entry.getKey() + " — "
                        + entry.getValue()
                        .setScale(0, RoundingMode.CEILING)
                        .toPlainString()
                        + " шт.")
                .collect(Collectors.joining("\n"));
    }

    @Override
    public Command getByType() {
        return Command.CALCULATE;
    }
}
