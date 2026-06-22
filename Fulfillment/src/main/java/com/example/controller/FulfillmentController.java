package com.example.controller;

import com.example.dto.FulfillmentRequestDTO;
import com.example.dto.FulfillmentResponseDTO;
import com.example.service.FulfillmentService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fulfillment")
public class FulfillmentController {

    private final FulfillmentService service;

    public FulfillmentController(FulfillmentService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<FulfillmentResponseDTO> create(
            @RequestBody FulfillmentRequestDTO dto) {
        return ResponseEntity.status(201).body(service.create(dto));
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<FulfillmentResponseDTO> getById(
            @PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/fetchAll")
    public ResponseEntity<List<FulfillmentResponseDTO>> fetchAll() {
        return ResponseEntity.ok(service.getAllInstructions());
    }

    @GetMapping("/getAll")
    public ResponseEntity<Page<FulfillmentResponseDTO>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.getAll(page, size));
    }

    @GetMapping("/findByOrderId/{orderId}")
    public ResponseEntity<List<FulfillmentResponseDTO>> findByOrderId(
            @PathVariable Long orderId) {
        return ResponseEntity.ok(service.getByOrderID(orderId));
    }

    @GetMapping("/findByStatus/{status}")
    public ResponseEntity<List<FulfillmentResponseDTO>> findByStatus(
            @PathVariable String status) {
        return ResponseEntity.ok(service.getByStatus(status));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<FulfillmentResponseDTO> update(
            @PathVariable Long id,
            @RequestBody FulfillmentRequestDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Fulfillment deleted successfully");
    }
}