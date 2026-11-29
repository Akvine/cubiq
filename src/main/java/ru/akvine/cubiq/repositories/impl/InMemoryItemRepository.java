package ru.akvine.cubiq.repositories.impl;

import org.apache.commons.collections4.MapUtils;
import ru.akvine.cubiq.repositories.ItemRepository;
import ru.akvine.cubiq.repositories.entities.ItemEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryItemRepository implements ItemRepository {
    private final static Map<Long, ItemEntity> ITEMS = new ConcurrentHashMap<>();
    private final static AtomicLong ID_SEQUENCE = new AtomicLong(0);

    @Override
    public List<ItemEntity> findAll() {
        return new ArrayList<>(ITEMS.values());
    }

    @Override
    public ItemEntity save(ItemEntity entityToSave) {
        if (entityToSave.getId() == null) {
            entityToSave.setId(ID_SEQUENCE.incrementAndGet());
            ITEMS.put(entityToSave.getId(), entityToSave);
            return entityToSave;
        } else {
            ItemEntity entityFromCache = ITEMS.get(entityToSave.getId());

            if (!entityFromCache.getName().equals(entityToSave.getName())) {
                entityFromCache.setName(entityToSave.getName());
            }

            if (entityFromCache.getItemType() != entityToSave.getItemType()) {
                entityFromCache.setItemType(entityToSave.getItemType());
            }

            if (MapUtils.isNotEmpty(entityFromCache.getLinks()) &&
                    !entityFromCache.getLinks().equals(entityToSave.getLinks())) {
                entityFromCache.setLinks(entityToSave.getLinks());
            }
        }

        return entityToSave;
    }

}
