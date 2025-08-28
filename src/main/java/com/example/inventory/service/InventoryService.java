package com.example.inventory.service;

import com.example.inventory.entity.Inventory;
import com.example.inventory.entity.InventoryMovement;
import com.example.inventory.entity.Product;
import com.example.inventory.repository.InventoryMovementRepository;
import com.example.inventory.repository.InventoryRepository;
import com.example.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class InventoryService {
    private final InventoryRepository inventoryRepository;
    private final InventoryMovementRepository movementRepository;
    private final ProductRepository productRepository;

    public InventoryService(InventoryRepository inventoryRepository, InventoryMovementRepository movementRepository, ProductRepository productRepository) {
        this.inventoryRepository = inventoryRepository;
        this.movementRepository = movementRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public InventoryMovement move(String sku, InventoryMovement.MovementType type, int quantity, String reference) {
        Product product = productRepository.findBySku(sku).orElseThrow();
        Inventory inventory = inventoryRepository.findByProduct(product).orElseThrow();
        int newQty = inventory.getQuantity() + (type == InventoryMovement.MovementType.IN ? quantity : -quantity);
        if (newQty < 0) throw new IllegalArgumentException("Insufficient stock");
        inventory.setQuantity(newQty);
        inventoryRepository.save(inventory);

        InventoryMovement movement = InventoryMovement.builder()
                .product(product)
                .type(type)
                .quantity(quantity)
                .reference(reference)
                .createdAt(OffsetDateTime.now())
                .build();
        return movementRepository.save(movement);
    }

    public int getQuantity(String sku) {
        Product product = productRepository.findBySku(sku).orElseThrow();
        Inventory inv = inventoryRepository.findByProduct(product).orElseThrow();
        return inv.getQuantity();
    }
}


