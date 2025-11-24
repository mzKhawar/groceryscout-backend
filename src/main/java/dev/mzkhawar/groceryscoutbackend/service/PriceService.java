package dev.mzkhawar.groceryscoutbackend.service;

import dev.mzkhawar.groceryscoutbackend.model.Price;
import dev.mzkhawar.groceryscoutbackend.repository.PriceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PriceService {

    private final PriceRepository priceRepository;

    public PriceService(PriceRepository priceRepository) {
        this.priceRepository = priceRepository;
    }

    public List<Price> getPricesForItem(Long itemId) {
        return priceRepository.findAllByItem_Id(itemId);
    }
}
