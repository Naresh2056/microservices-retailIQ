package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "inventory-service", url = "http://localhost:8096")
public interface InventoryServiceClient {

    @GetMapping("/inventory/api/available")
    boolean isAvailable(
            @RequestParam String sku,
            @RequestParam int quantity,
            @RequestParam int inventoryId);

    @PutMapping("/inventory/api/deduct")
    void deductInventory(
            @RequestParam String sku,
            @RequestParam int quantity,
            @RequestParam int inventoryId);
}