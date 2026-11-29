package ru.akvine.cubiq.repositories;

import ru.akvine.cubiq.repositories.entities.ItemEntity;

import java.util.List;

public interface ItemRepository {
    List<ItemEntity> findAll();

    ItemEntity save(ItemEntity entityToSave);
}
