package dev.mzkhawar.groceryscoutbackend.unit.controller;

import dev.mzkhawar.groceryscoutbackend.dto.ItemDto;
import dev.mzkhawar.groceryscoutbackend.mapper.ItemMapper;
import dev.mzkhawar.groceryscoutbackend.model.Item;
import dev.mzkhawar.groceryscoutbackend.repository.ItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ItemController.class)
public class ItemControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    ItemRepository itemRepository;

    @MockitoBean
    ItemMapper itemMapper;

    @Autowired
    ObjectMapper objectMapper;

    private List<Item> items;
    private List<ItemDto> dtoList;

    @BeforeEach
    void setUp() {
        items = List.of(
                new Item.Builder()
                        .name("Milk")
                        .category("Dairy")
                        .build(),
                new Item.Builder()
                        .name("Orange")
                        .category("Produce")
                        .build()
        );

        dtoList = List.of(
                new ItemDto(1L, "Milk", "Dairy"),
                new ItemDto(2L, "Orange", "Produce")
        );
    }


    @Test
    void shouldGetAllItems() throws Exception {
        Mockito.when(itemRepository.findAll()).thenReturn(items);
        Mockito.when(itemMapper.toDto(items)).thenReturn(dtoList);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/items"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(dtoList)));
    }

}
