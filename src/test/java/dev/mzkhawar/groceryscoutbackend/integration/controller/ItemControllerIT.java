package dev.mzkhawar.groceryscoutbackend.integration.controller;

import dev.mzkhawar.groceryscoutbackend.model.Item;
import dev.mzkhawar.groceryscoutbackend.repository.ItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.List;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class ItemControllerIT {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ItemRepository itemRepository;

    @BeforeEach
    void setUp() {
        itemRepository.saveAll(List.of(
                new Item.Builder()
                        .name("Milk")
                        .category("Dairy")
                        .build(),
                new Item.Builder()
                        .name("Orange")
                        .category("Produce")
                        .build()));
    }

    @Test
    void shouldGetAllItems() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/items"))
                .andExpectAll(
                        status().isOk(),
                        jsonPath("$[0].name").value("Milk"),
                        jsonPath("$[0].category").value("Dairy"),
                        jsonPath("$[1].name").value("Orange"),
                        jsonPath("$[1].category").value("Produce")
                );
    }
}
