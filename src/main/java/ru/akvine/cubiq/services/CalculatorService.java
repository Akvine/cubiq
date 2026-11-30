package ru.akvine.cubiq.services;

import java.math.BigDecimal;
import java.util.Map;

public interface CalculatorService {
    /**
     * Вычисляет кол-во
     * @param id идентификатор предмета
     * @return расчитанную стоимость в виде связки id предмета <-> кол-во
     */
    Map<Long, BigDecimal> calculate(Long id);
}
