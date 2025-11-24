package dev.mzkhawar.groceryscoutbackend.mapper;

import dev.mzkhawar.groceryscoutbackend.dto.ItemDto;
import dev.mzkhawar.groceryscoutbackend.model.Item;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ItemMapper {

    public ItemDto toDto(Item item) {
        return new ItemDto(item.getId(), item.getName(), item.getCategory());
    }

    public List<ItemDto> toDto(List<Item> items) {
        return items.stream().map(this::toDto).toList();
    }

    public Item toEntity(ItemDto dto) {
        return new Item.Builder()
                .name(dto.name())
                .category(dto.category())
                .build();
    }
}
