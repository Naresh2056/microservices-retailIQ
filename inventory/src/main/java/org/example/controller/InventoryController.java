package org.example.controller;

import org.example.dto.InventoryRequestDto;
import org.example.dto.InventoryResponseDto;
import org.example.service.InventoryService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory/api")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }
    @PostMapping("/add")
    public ResponseEntity<InventoryResponseDto> create(@RequestBody InventoryRequestDto dto) {
        return ResponseEntity.status(201).body(service.create(dto));
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<InventoryResponseDto> getById(@PathVariable int id) {
        return ResponseEntity.ok(service.getById(id));
    }



    @GetMapping("/findAll")
    public ResponseEntity<List<InventoryResponseDto>> fetchAll() {
        return ResponseEntity.ok(service.fetchAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<InventoryResponseDto> update(
            @PathVariable int id,
            @RequestBody InventoryRequestDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        service.delete(id);
        return ResponseEntity.ok("Inventory deleted successfully");
    }
    @GetMapping("/available")
    public ResponseEntity<Boolean> isAvailable(
            @RequestParam String sku,
            @RequestParam int quantity,
            @RequestParam int inventoryId) {
        return ResponseEntity.ok(service.isAvailable(sku, quantity, inventoryId));
    }
    @PutMapping("/deduct")
    public ResponseEntity<String> deductInventory(
            @RequestParam String sku,
            @RequestParam int quantity,
            @RequestParam int inventoryId) {
        service.deductInventory(sku, quantity, inventoryId);
        return ResponseEntity.ok("Inventory deducted successfully");
    }
}
