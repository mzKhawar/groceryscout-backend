package dev.mzkhawar.groceryscoutbackend.repository;

import dev.mzkhawar.groceryscoutbackend.model.Price;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PriceRepository extends JpaRepository<Price, Long> {
    List<Price> findAllByItem_Id(Long itemId);
}
