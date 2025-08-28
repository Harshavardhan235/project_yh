package com.example.inventory.service;

import com.example.inventory.entity.Inventory;
import com.example.inventory.entity.InventoryMovement;
import com.example.inventory.entity.Product;
import com.example.inventory.repository.InventoryMovementRepository;
import com.example.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {
    private final InventoryRepository inventoryRepository;
    private final InventoryMovementRepository movementRepository;

    public AnalyticsService(InventoryRepository inventoryRepository, InventoryMovementRepository movementRepository) {
        this.inventoryRepository = inventoryRepository;
        this.movementRepository = movementRepository;
    }

    public List<Product> lowStockProducts() {
        // naive: load all inventory and filter by product.reorderLevel
        return inventoryRepository.findAll().stream()
                .filter(inv -> inv.getProduct().getReorderLevel() != null && inv.getQuantity() <= inv.getProduct().getReorderLevel())
                .map(Inventory::getProduct)
                .collect(Collectors.toList());
    }

    public Map<String, Long> topMovementsLastDays(int days, int limit) {
        OffsetDateTime since = OffsetDateTime.now().minusDays(days);
        return movementRepository.findByCreatedAtAfter(since).stream()
                .collect(Collectors.groupingBy(m -> m.getProduct().getSku(), Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(limit)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public int totalSkus() { return (int) inventoryRepository.count(); }
}


