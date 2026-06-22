package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@FeignClient(name = "inventory-service", url = "http://localhost:8096")
public interface InventoryClient {
    @GetMapping("/inventory/api/findAll")  // correct path
    List<Map<String, Object>> getAllInventory();
}