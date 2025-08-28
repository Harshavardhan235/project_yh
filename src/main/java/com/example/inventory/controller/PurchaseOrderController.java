package com.example.inventory.controller;

import com.example.inventory.dto.PurchaseOrderDtos;
import com.example.inventory.entity.PurchaseOrder;
import com.example.inventory.repository.PurchaseOrderRepository;
import com.example.inventory.service.PurchaseOrderService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchase-orders")
public class PurchaseOrderController {
    private final PurchaseOrderService purchaseOrderService;
    private final PurchaseOrderRepository purchaseOrderRepository;

    public PurchaseOrderController(PurchaseOrderService purchaseOrderService, PurchaseOrderRepository purchaseOrderRepository) {
        this.purchaseOrderService = purchaseOrderService;
        this.purchaseOrderRepository = purchaseOrderRepository;
    }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @PostMapping
    public PurchaseOrder create(@Valid @RequestBody PurchaseOrderDtos.CreateRequest request) {
        return purchaseOrderService.create(request);
    }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @PostMapping("/{id}/approve")
    public PurchaseOrder approve(@PathVariable Long id) { return purchaseOrderService.approve(id); }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @PostMapping("/{id}/receive")
    public PurchaseOrder receive(@PathVariable Long id) { return purchaseOrderService.receive(id); }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @PostMapping("/{id}/cancel")
    public PurchaseOrder cancel(@PathVariable Long id) { return purchaseOrderService.cancel(id); }

    @GetMapping
    public List<PurchaseOrder> list() { return purchaseOrderRepository.findAll(); }
}


