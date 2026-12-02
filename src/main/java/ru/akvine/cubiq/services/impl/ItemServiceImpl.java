package ru.akvine.cubiq.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.akvine.cubiq.exceptions.ItemEntityNotFoundException;
import ru.akvine.cubiq.models.ItemModel;
import ru.akvine.cubiq.repositories.ItemRepository;
import ru.akvine.cubiq.services.ItemService;

import java.util.Collection;
import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {
    private final ItemRepository itemRepository;

    @Override
    public ItemModel getById(Long id) {
        return itemRepository
                .findById(id)
                .map(ItemModel::new)
                .orElseThrow(() -> new ItemEntityNotFoundException("Item with id = [" + id + "] not found!"));
    }

    @Override
    public List<ItemModel> getAll(Collection<Long> ids) {
        return itemRepository.findAll(ids).stream().map(ItemModel::new).toList();
    }

    @Override
    public List<ItemModel> getAllByName(String name) {
        return itemRepository.findAll().stream()
                .filter(item -> item.getName().toLowerCase().contains(name.toLowerCase(Locale.ROOT)))
                .map(ItemModel::new)
                .toList();
    }
}
