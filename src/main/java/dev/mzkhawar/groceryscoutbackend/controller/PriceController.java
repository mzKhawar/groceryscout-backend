package dev.mzkhawar.groceryscoutbackend.controller;

import dev.mzkhawar.groceryscoutbackend.model.Price;
import dev.mzkhawar.groceryscoutbackend.service.PriceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/items/{itemId}/prices")
public class PriceController {

    private final PriceService priceService;

    public PriceController(PriceService priceService) {
        this.priceService = priceService;
    }

    @GetMapping
    public ResponseEntity<List<Price>> getPricesForItem(@PathVariable Long itemId) {
        return ResponseEntity.ok(priceService.getPricesForItem(itemId));
    }
}
