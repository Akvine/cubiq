package ru.akvine.cubiq.repositories;

import ru.akvine.cubiq.repositories.entities.ItemEntity;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface ItemRepository {
    Optional<ItemEntity> findById(Long id);

    List<ItemEntity> findAll();

    List<ItemEntity> findAll(Collection<Long> ids);

    ItemEntity save(ItemEntity entityToSave);

    List<ItemEntity> saveAll(Collection<ItemEntity> entitiesToSave);
}
