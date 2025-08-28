package com.example.inventory.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

public class PurchaseOrderDtos {
    @Data
    public static class CreateRequest {
        @NotNull
        private Long supplierId;
        @NotNull
        private List<Item> items;
    }

    @Data
    public static class Item {
        @NotNull
        private String sku;
        @Min(1)
        private int quantity;
    }
}


