package ru.akvine.cubiq.repositories.impl;

import org.apache.commons.collections4.MapUtils;
import ru.akvine.cubiq.repositories.ItemRepository;
import ru.akvine.cubiq.repositories.entities.ItemEntity;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryItemRepository implements ItemRepository {
    private final static Map<Long, ItemEntity> ITEMS = new ConcurrentHashMap<>();
    private final static AtomicLong ID_SEQUENCE = new AtomicLong(0);

    @Override
    public Optional<ItemEntity> findById(Long id) {
        if (ITEMS.containsKey(id)) {
            return Optional.of(ITEMS.get(id));
        }

        return Optional.empty();
    }

    @Override
    public List<ItemEntity> findAll() {
        return new ArrayList<>(ITEMS.values());
    }

    @Override
    public List<ItemEntity> findAll(Collection<Long> ids) {
        // remove duplicates
        Set<Long> identificators = new HashSet<>(ids);

        List<ItemEntity> result = new ArrayList<>();
        for (Long id : identificators) {
            if (ITEMS.containsKey(id)) {
                result.add(ITEMS.get(id));
            }
        }

        return result;
    }

    @Override
    public ItemEntity save(ItemEntity entityToSave) {
        if (entityToSave.getId() == null) {
            entityToSave.setId(ID_SEQUENCE.incrementAndGet());
            ITEMS.put(entityToSave.getId(), entityToSave);
            return entityToSave;
        } else {
            ItemEntity entityFromCache = ITEMS.get(entityToSave.getId());
            if (entityFromCache == null) {
                ITEMS.put(entityToSave.getId(), entityToSave);
                ID_SEQUENCE.incrementAndGet();
                return entityToSave;
            }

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

    @Override
    public List<ItemEntity> saveAll(Collection<ItemEntity> entitiesToSave) {
        List<ItemEntity> saved = new ArrayList<>();
        for (ItemEntity entity : entitiesToSave) {
            saved.add(save(entity));
        }
        return saved;
    }

}
