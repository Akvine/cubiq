package ru.akvine.cubiq.services;

import ru.akvine.cubiq.models.ItemModel;

import java.util.Collection;
import java.util.List;

public interface ItemService {
    ItemModel getById(Long id);

    List<ItemModel> getAll(Collection<Long> ids);

    List<ItemModel> getAllByName(String name);
}
