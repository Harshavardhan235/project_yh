package com.example.inventory.controller;

import com.example.inventory.entity.Product;
import com.example.inventory.service.ProductService;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> list() { return productService.listAll(); }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) { return productService.getProduct(id); }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @PostMapping
    public Product create(@RequestParam String sku,
                          @RequestParam String name,
                          @RequestParam Long categoryId,
                          @RequestParam(required = false) String description,
                          @RequestParam BigDecimal price,
                          @RequestParam(defaultValue = "0") @Min(0) Integer reorderLevel,
                          @RequestParam(defaultValue = "0") @Min(0) Integer initialQuantity) {
        return productService.createProduct(sku, name, categoryId, description, price, reorderLevel, initialQuantity);
    }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id,
                          @RequestParam(required = false) String name,
                          @RequestParam(required = false) Long categoryId,
                          @RequestParam(required = false) String description,
                          @RequestParam(required = false) BigDecimal price,
                          @RequestParam(required = false) Integer reorderLevel) {
        return productService.update(id, name, categoryId, description, price, reorderLevel);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}


