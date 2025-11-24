package dev.mzkhawar.groceryscoutbackend.service;

import dev.mzkhawar.groceryscoutbackend.model.Item;
import dev.mzkhawar.groceryscoutbackend.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<Item> getItems() {
        return itemRepository.findAll();
    }
}
