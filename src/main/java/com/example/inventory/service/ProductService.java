package com.example.inventory.service;

import com.example.inventory.entity.Category;
import com.example.inventory.entity.Inventory;
import com.example.inventory.entity.Product;
import com.example.inventory.repository.CategoryRepository;
import com.example.inventory.repository.InventoryRepository;
import com.example.inventory.repository.ProductRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final InventoryRepository inventoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository, InventoryRepository inventoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.inventoryRepository = inventoryRepository;
    }

    @Transactional
    public Product createProduct(String sku, String name, Long categoryId, String description, BigDecimal price, Integer reorderLevel, Integer initialQuantity) {
        Category category = categoryRepository.findById(categoryId).orElseThrow();
        Product product = Product.builder()
                .sku(sku)
                .name(name)
                .category(category)
                .description(description)
                .price(price)
                .reorderLevel(reorderLevel)
                .build();
        product = productRepository.save(product);
        Inventory inv = Inventory.builder().product(product).quantity(initialQuantity == null ? 0 : initialQuantity).build();
        inventoryRepository.save(inv);
        return product;
    }

    @Cacheable(value = "product", key = "#id")
    public Product getProduct(Long id) { return productRepository.findById(id).orElseThrow(); }

    @Cacheable(value = "productBySku", key = "#sku")
    public Product getBySku(String sku) { return productRepository.findBySku(sku).orElseThrow(); }

    public List<Product> listAll() { return productRepository.findAll(); }

    @Transactional
    @CachePut(value = "product", key = "#id")
    public Product update(Long id, String name, Long categoryId, String description, BigDecimal price, Integer reorderLevel) {
        Product p = productRepository.findById(id).orElseThrow();
        if (name != null) p.setName(name);
        if (categoryId != null) p.setCategory(categoryRepository.findById(categoryId).orElseThrow());
        if (description != null) p.setDescription(description);
        if (price != null) p.setPrice(price);
        if (reorderLevel != null) p.setReorderLevel(reorderLevel);
        return productRepository.save(p);
    }

    @Transactional
    @CacheEvict(value = {"product", "productBySku"}, allEntries = true)
    public void delete(Long id) { productRepository.deleteById(id); }
}


