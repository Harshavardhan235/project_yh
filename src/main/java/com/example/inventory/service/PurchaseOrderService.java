package com.example.inventory.service;

import com.example.inventory.dto.PurchaseOrderDtos;
import com.example.inventory.entity.*;
import com.example.inventory.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class PurchaseOrderService {
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final SupplierRepository supplierRepository;
    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;
    private final InventoryMovementRepository movementRepository;

    public PurchaseOrderService(PurchaseOrderRepository purchaseOrderRepository,
                                SupplierRepository supplierRepository,
                                ProductRepository productRepository,
                                InventoryRepository inventoryRepository,
                                InventoryMovementRepository movementRepository) {
        this.purchaseOrderRepository = purchaseOrderRepository;
        this.supplierRepository = supplierRepository;
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
        this.movementRepository = movementRepository;
    }

    @Transactional
    public PurchaseOrder create(PurchaseOrderDtos.CreateRequest request) {
        Supplier supplier = supplierRepository.findById(request.getSupplierId()).orElseThrow();
        PurchaseOrder po = PurchaseOrder.builder()
                .supplier(supplier)
                .status(PurchaseOrder.Status.CREATED)
                .createdAt(OffsetDateTime.now())
                .build();
        po = purchaseOrderRepository.save(po);
        for (PurchaseOrderDtos.Item item : request.getItems()) {
            Product product = productRepository.findBySku(item.getSku()).orElseThrow();
            PurchaseOrderItem poi = PurchaseOrderItem.builder()
                    .purchaseOrder(po)
                    .product(product)
                    .quantity(item.getQuantity())
                    .build();
            po.getItems().add(poi);
        }
        return purchaseOrderRepository.save(po);
    }

    @Transactional
    public PurchaseOrder approve(Long id) {
        PurchaseOrder po = purchaseOrderRepository.findById(id).orElseThrow();
        po.setStatus(PurchaseOrder.Status.APPROVED);
        return purchaseOrderRepository.save(po);
    }

    @Transactional
    public PurchaseOrder receive(Long id) {
        PurchaseOrder po = purchaseOrderRepository.findById(id).orElseThrow();
        if (po.getStatus() == PurchaseOrder.Status.CANCELLED) {
            throw new IllegalStateException("Cannot receive a cancelled order");
        }
        for (PurchaseOrderItem item : po.getItems()) {
            Inventory inventory = inventoryRepository.findByProduct(item.getProduct()).orElseGet(() ->
                    inventoryRepository.save(Inventory.builder().product(item.getProduct()).quantity(0).build())
            );
            inventory.setQuantity(inventory.getQuantity() + item.getQuantity());
            inventoryRepository.save(inventory);
            movementRepository.save(InventoryMovement.builder()
                    .product(item.getProduct())
                    .type(InventoryMovement.MovementType.IN)
                    .quantity(item.getQuantity())
                    .reference("PO-" + po.getId())
                    .createdAt(OffsetDateTime.now())
                    .build());
        }
        po.setStatus(PurchaseOrder.Status.RECEIVED);
        return purchaseOrderRepository.save(po);
    }

    @Transactional
    public PurchaseOrder cancel(Long id) {
        PurchaseOrder po = purchaseOrderRepository.findById(id).orElseThrow();
        po.setStatus(PurchaseOrder.Status.CANCELLED);
        return purchaseOrderRepository.save(po);
    }
}


