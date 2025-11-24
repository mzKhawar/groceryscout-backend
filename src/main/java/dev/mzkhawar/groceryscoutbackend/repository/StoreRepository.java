package dev.mzkhawar.groceryscoutbackend.repository;

import dev.mzkhawar.groceryscoutbackend.model.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StoreRepository extends JpaRepository<Store, Long> {
}
