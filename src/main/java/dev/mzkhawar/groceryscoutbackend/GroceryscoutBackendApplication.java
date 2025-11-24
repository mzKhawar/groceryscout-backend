package dev.mzkhawar.groceryscoutbackend;

import dev.mzkhawar.groceryscoutbackend.model.Item;
import dev.mzkhawar.groceryscoutbackend.model.Price;
import dev.mzkhawar.groceryscoutbackend.model.Store;
import dev.mzkhawar.groceryscoutbackend.repository.ItemRepository;
import dev.mzkhawar.groceryscoutbackend.repository.PriceRepository;
import dev.mzkhawar.groceryscoutbackend.repository.StoreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@SpringBootApplication
public class GroceryscoutBackendApplication {

    static void main(String[] args) {
        SpringApplication.run(GroceryscoutBackendApplication.class, args);
    }

}


