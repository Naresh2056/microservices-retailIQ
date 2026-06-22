package com.example.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.dto.ReplenishmentOrderDTO;
import com.example.dto.ReplenishmentOrderResponseDTO;
import com.example.entity.ReplenishmentOrder;
import com.example.service.ReplenishmentOrderService;

@RestController
@RequestMapping("/replenishment")
public class ReplenishmentOrderController {

    @Autowired
    private ReplenishmentOrderService service;

    @PostMapping("/add")
    public ResponseEntity<ReplenishmentOrderResponseDTO> addOrder(
            @RequestBody ReplenishmentOrderDTO orderDTO) {

        System.out.println("=== ADD REPLENISHMENT ===");

        if (orderDTO == null || orderDTO.getReplenishmentOrder() == null) {
            ReplenishmentOrderResponseDTO err = new ReplenishmentOrderResponseDTO();
            err.setStatusCode(400);
            err.setMessage("Request body missing replenishmentOrder");
            return ResponseEntity.badRequest().body(err);
        }

        try {
            ReplenishmentOrder saved = service.addReplenishmentOrder(
                    orderDTO.getReplenishmentOrder());
            ReplenishmentOrderResponseDTO response = new ReplenishmentOrderResponseDTO();
            if (saved == null) {
                response.setStatusCode(404);
                response.setMessage("SKU or Location not found. Please verify SKU and LocationIds.");
                return ResponseEntity.status(404).body(response);
            }
            response.setReplenishmentOrder(saved);
            response.setStatusCode(201);
            response.setMessage("Replenishment Order added successfully");
            return ResponseEntity.status(201).body(response);
        } catch (Exception e) {
            ReplenishmentOrderResponseDTO err = new ReplenishmentOrderResponseDTO();
            err.setStatusCode(500);
            err.setMessage("Error: " + e.getMessage());
            return ResponseEntity.internalServerError().body(err);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<ReplenishmentOrderResponseDTO> updateOrder(
            @RequestBody ReplenishmentOrderDTO orderDTO) {

        if (orderDTO == null || orderDTO.getReplenishmentOrder() == null) {
            ReplenishmentOrderResponseDTO err = new ReplenishmentOrderResponseDTO();
            err.setStatusCode(400);
            err.setMessage("Request body missing replenishmentOrder");
            return ResponseEntity.badRequest().body(err);
        }

        try {
            ReplenishmentOrder updated = service.updateReplenishmentOrder(
                    orderDTO.getReplenishmentOrder());
            ReplenishmentOrderResponseDTO response = new ReplenishmentOrderResponseDTO();
            if (updated == null) {
                response.setStatusCode(404);
                response.setMessage("Replenishment order not found or SKU/Location invalid.");
                return ResponseEntity.status(404).body(response);
            }
            response.setReplenishmentOrder(updated);
            response.setStatusCode(200);
            response.setMessage("Replenishment Order updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ReplenishmentOrderResponseDTO err = new ReplenishmentOrderResponseDTO();
            err.setStatusCode(500);
            err.setMessage("Error: " + e.getMessage());
            return ResponseEntity.internalServerError().body(err);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ReplenishmentOrderResponseDTO> deleteOrder(
            @PathVariable Long id) {

        try {
            String message = service.deleteReplenishmentOrder(id);
            ReplenishmentOrderResponseDTO response = new ReplenishmentOrderResponseDTO();
            boolean notFound = message.contains("not found");
            response.setStatusCode(notFound ? 404 : 200);
            response.setMessage(message);
            return notFound
                    ? ResponseEntity.status(404).body(response)
                    : ResponseEntity.ok(response);
        } catch (Exception e) {
            ReplenishmentOrderResponseDTO err = new ReplenishmentOrderResponseDTO();
            err.setStatusCode(500);
            err.setMessage("Error: " + e.getMessage());
            return ResponseEntity.internalServerError().body(err);
        }
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<ReplenishmentOrderResponseDTO> findOrder(
            @PathVariable Long id) {

        ReplenishmentOrder found = service.findReplenishmentOrderById(id);
        ReplenishmentOrderResponseDTO response = new ReplenishmentOrderResponseDTO();
        if (found == null) {
            response.setStatusCode(404);
            response.setMessage("Replenishment order not found with ID: " + id);
            return ResponseEntity.status(404).body(response);
        }
        response.setReplenishmentOrder(found);
        response.setStatusCode(200);
        response.setMessage("Replenishment order fetched successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/fetchAll")
    public ResponseEntity<List<ReplenishmentOrder>> fetchAll() {
        return ResponseEntity.ok(service.fetchAll());
    }

    @GetMapping("/fetchAllPaginated")
    public ResponseEntity<Page<ReplenishmentOrder>> fetchAllPaginated(
            @RequestParam int pgno,
            @RequestParam int size,
            @RequestParam String sorting,
            @RequestParam boolean asc) {

        Sort sort = asc ? Sort.by(sorting).ascending()
                        : Sort.by(sorting).descending();
        Pageable pageable = PageRequest.of(pgno, size, sort);
        return ResponseEntity.ok(service.getAllOrdersWithPagination(pageable));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ReplenishmentOrder>> getByStatus(
            @PathVariable String status) {
        return ResponseEntity.ok(service.getOrdersByStatus(status));
    }
}