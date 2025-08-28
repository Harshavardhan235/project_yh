package com.example.inventory.controller;

import com.example.inventory.entity.Supplier;
import com.example.inventory.service.SupplierService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {
    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) { this.supplierService = supplierService; }

    @GetMapping
    public List<Supplier> list() { return supplierService.list(); }

    @GetMapping("/{id}")
    public Supplier get(@PathVariable Long id) { return supplierService.get(id); }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @PostMapping
    public Supplier create(@RequestBody Supplier s) { return supplierService.create(s); }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @PutMapping("/{id}")
    public Supplier update(@PathVariable Long id, @RequestBody Supplier s) { return supplierService.update(id, s); }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { supplierService.delete(id); return ResponseEntity.noContent().build(); }
}


