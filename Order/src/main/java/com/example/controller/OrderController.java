package com.example.controller;

import com.example.dto.OrderRequestDTO;
import com.example.dto.OrderResponseDTO;
import com.example.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public ResponseEntity<OrderResponseDTO> createOrder(
            @RequestBody OrderRequestDTO dto) {
        return ResponseEntity.status(201).body(service.createOrder(dto));
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<OrderResponseDTO> getOrderById(
            @PathVariable Long id) {
        return ResponseEntity.ok(service.getOrderById(id));
    }

    @GetMapping("/fetchAll")
    public ResponseEntity<Page<OrderResponseDTO>> getAllOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.getAllOrders(page, size));
    }

    @GetMapping("/findByCustomer/{customerId}")
    public ResponseEntity<List<OrderResponseDTO>> findByCustomer(
            @PathVariable Long customerId) {
        return ResponseEntity.ok(service.getByCustomerID(customerId));
    }

    @GetMapping("/findByStatus/{status}")
    public ResponseEntity<List<OrderResponseDTO>> findByStatus(
            @PathVariable String status) {
        return ResponseEntity.ok(service.getByStatus(status));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<OrderResponseDTO> updateOrder(
            @PathVariable int id,
            @RequestBody OrderRequestDTO dto) {
        return ResponseEntity.ok(service.updateOrder(id, dto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteOrder(
            @PathVariable int id) {
        service.deleteOrder(id);
        return ResponseEntity.ok("Order deleted successfully");
    }
}