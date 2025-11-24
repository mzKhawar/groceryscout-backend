package dev.mzkhawar.groceryscoutbackend.config;

import dev.mzkhawar.groceryscoutbackend.model.Item;
import dev.mzkhawar.groceryscoutbackend.model.Price;
import dev.mzkhawar.groceryscoutbackend.model.Store;
import dev.mzkhawar.groceryscoutbackend.repository.ItemRepository;
import dev.mzkhawar.groceryscoutbackend.repository.PriceRepository;
import dev.mzkhawar.groceryscoutbackend.repository.StoreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Configuration
public class DataSeeder {

    @Bean
    @Profile("!test")
    public CommandLineRunner loadData(ItemRepository itemRepository, StoreRepository storeRepository, PriceRepository priceRepository) {
        return args -> {
            // Stores
            Store walmart = new Store.Builder().name("Walmart").build();
            storeRepository.save(walmart);
            Store target = new Store.Builder().name("Target").build();
            storeRepository.save(target);

            // Items
            Item banana = new Item.Builder().name("banana").category("produce").build();
            itemRepository.save(banana);

            Item apple = new Item.Builder().name("apple").category("produce").build();
            itemRepository.save(apple);

            Price applePrice1 = new Price.Builder()
                    .item(apple)
                    .store(walmart)
                    .price(new BigDecimal("4.47"))
                    .quantity(new BigDecimal("3.0"))
                    .unit("lbs")
                    .unitPrice(new BigDecimal("1.49"))
                    .updatedAt(LocalDateTime.now())
                    .build();
            priceRepository.save(applePrice1);

            Price applePrice2 = new Price.Builder()
                    .item(apple)
                    .store(target)
                    .price(new BigDecimal("4.73"))
                    .quantity(new BigDecimal("2.5"))
                    .unit("lbs")
                    .unitPrice(new BigDecimal("1.89"))
                    .updatedAt(LocalDateTime.now())
                    .build();
            priceRepository.save(applePrice2);

            Price bananaPrice1 = new Price.Builder()
                    .item(banana)
                    .store(walmart)
                    .price(new BigDecimal("1.52"))
                    .quantity(new BigDecimal("2.8"))
                    .unit("lbs")
                    .unitPrice(new BigDecimal("0.54"))
                    .updatedAt(LocalDateTime.now())
                    .build();
            priceRepository.save(bananaPrice1);

            Price bananaPrice2 = new Price.Builder()
                    .item(banana)
                    .store(target)
                    .price(new BigDecimal("1.40"))
                    .quantity(new BigDecimal("2.0"))
                    .unit("lbs")
                    .unitPrice(new BigDecimal("0.70"))
                    .updatedAt(LocalDateTime.now())
                    .build();
            priceRepository.save(bananaPrice2);
        };

    }
}
