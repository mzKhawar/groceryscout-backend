package dev.mzkhawar.groceryscoutbackend.controller;

import dev.mzkhawar.groceryscoutbackend.dto.ItemDto;
import dev.mzkhawar.groceryscoutbackend.mapper.ItemMapper;
import dev.mzkhawar.groceryscoutbackend.repository.ItemRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    public ItemController(ItemRepository itemRepository, ItemMapper itemMapper) {
        this.itemRepository = itemRepository;
        this.itemMapper = itemMapper;
    }

    @GetMapping
    public ResponseEntity<List<ItemDto>> getItems() {
        return ResponseEntity.ok(itemMapper.toDto(itemRepository.findAll()));
    }

}
