package com.example.inventory.controller;

import com.example.inventory.entity.Product;
import com.example.inventory.service.AnalyticsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {
    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) { this.analyticsService = analyticsService; }

    @GetMapping("/low-stock")
    public List<Product> lowStock() { return analyticsService.lowStockProducts(); }

    @GetMapping("/top-movements")
    public Map<String, Long> topMovements(@RequestParam(defaultValue = "30") int days,
                                          @RequestParam(defaultValue = "10") int limit) {
        return analyticsService.topMovementsLastDays(days, limit);
    }

    @GetMapping("/summary")
    public Map<String, Object> summary() {
        return Map.of(
                "totalSkus", analyticsService.totalSkus(),
                "lowStockCount", analyticsService.lowStockProducts().size()
        );
    }
}


