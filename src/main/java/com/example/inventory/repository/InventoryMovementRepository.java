package com.example.inventory.repository;

import com.example.inventory.entity.InventoryMovement;
import com.example.inventory.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.time.OffsetDateTime;

public interface InventoryMovementRepository extends JpaRepository<InventoryMovement, Long> {
    List<InventoryMovement> findByProductOrderByCreatedAtDesc(Product product);
    List<InventoryMovement> findByCreatedAtAfter(OffsetDateTime after);
}


