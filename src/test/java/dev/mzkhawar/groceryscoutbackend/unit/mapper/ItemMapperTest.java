package dev.mzkhawar.groceryscoutbackend.unit.mapper;

import dev.mzkhawar.groceryscoutbackend.dto.ItemDto;
import dev.mzkhawar.groceryscoutbackend.model.Item;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemMapperTest {

    private ItemMapper itemMapper;

    @BeforeEach
    void setUp() {
        itemMapper = new ItemMapper();
    }

    @Test
    void shouldMapEntityToDto() {
        Item entity = new Item.Builder()
                .name("test item")
                .category("testCategory")
                .build();
        ItemDto dto = itemMapper.toDto(entity);

        assertEquals(entity.getName(), dto.name());
        assertEquals(entity.getCategory(), dto.category());
    }

    @Test
    void shouldMapEntityListToDtoList() {
        Item item1 = new Item.Builder().name("test item 1").category("category1").build();
        Item item2 = new Item.Builder().name("test item 2").category("category1").build();
        Item item3 = new Item.Builder().name("test item 3").category("category1").build();

        List<Item> items = List.of(item1, item2, item3);
        List<ItemDto> dtoList = itemMapper.toDto(items);

        assertEquals(3, dtoList.size());

        assertEquals(item1.getName(), dtoList.get(0).name());
        assertEquals(item2.getName(), dtoList.get(1).name());
        assertEquals(item3.getName(), dtoList.get(2).name());

        assertEquals(item1.getCategory(), dtoList.get(0).category());
        assertEquals(item2.getCategory(), dtoList.get(1).category());
        assertEquals(item3.getCategory(), dtoList.get(2).category());
    }

    @Test
    void shouldMapDtoToEntity() {
        ItemDto dto = new ItemDto(1L, "test item", "testCategory");
        Item entity = itemMapper.toEntity(dto);

        assertEquals(dto.name(), entity.getName());
        assertEquals(dto.category(), entity.getCategory());
    }
}
