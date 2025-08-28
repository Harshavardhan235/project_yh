package com.example.inventory.controller;

import com.example.inventory.entity.InventoryMovement;
import com.example.inventory.service.InventoryService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','STAFF')")
    @PostMapping("/move")
    public InventoryMovement move(@RequestParam String sku,
                                  @RequestParam InventoryMovement.MovementType type,
                                  @RequestParam int quantity,
                                  @RequestParam(required = false) String reference) {
        return inventoryService.move(sku, type, quantity, reference);
    }

    @GetMapping("/quantity/{sku}")
    public int getQuantity(@PathVariable String sku) {
        return inventoryService.getQuantity(sku);
    }
}


