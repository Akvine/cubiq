package ru.akvine.cubiq.cli.annotations;


import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Помечает Spring-компонент, который регистрируется в контексте приложения
 * только при включённой CLI-функциональности через свойство конфигурации
 * {@code cli.enabled=true}.
 *
 * <p>Объединяет аннотации {@link Component} и {@link ConditionalOnProperty}.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Component
@ConditionalOnProperty(name = "cli.enabled", havingValue = "true")
public @interface CliComponent {
}
