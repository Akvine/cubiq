package ru.akvine.cubiq.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.akvine.cubiq.repositories.ItemRepository;
import ru.akvine.cubiq.repositories.impl.InMemoryItemRepository;

@Configuration
public class DAOConfig {

    @Bean
    @ConditionalOnProperty(name = "item.repository.type", havingValue = "memory")
    public ItemRepository itemRepository() {
        return new InMemoryItemRepository();
    }
}
