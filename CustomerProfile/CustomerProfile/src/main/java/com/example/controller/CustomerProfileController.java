package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.dto.CustomerProfileDTO;
import com.example.dto.CustomerProfileResponseDTO;
import com.example.entity.CustomerProfile;
import com.example.service.CustomerProfileService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/customer")
@Tag(name = "Customer Profile", description = "Customer profile and personalization APIs")
public class CustomerProfileController {

    @Autowired
    private CustomerProfileService service;

    @Operation(summary = "Add a new customer profile")
    @PostMapping("/add")
    public ResponseEntity<CustomerProfileResponseDTO> addCustomer(
            @RequestBody CustomerProfileDTO customerDTO) {

        CustomerProfile saved = service.addCustomerProfile(customerDTO);
        CustomerProfileResponseDTO response = new CustomerProfileResponseDTO();
        response.setCustomerProfile(saved);
        response.setStatusCode(201);
        response.setMessage("Customer Profile added successfully");
        return ResponseEntity.status(201).body(response);
    }

    @Operation(summary = "Update customer profile")
    @PutMapping("/update")
    public ResponseEntity<CustomerProfileResponseDTO> updateCustomer(
            @RequestBody CustomerProfileDTO customerDTO) {

        CustomerProfile updated = service.updateCustomerProfile(customerDTO);
        CustomerProfileResponseDTO response = new CustomerProfileResponseDTO();

        if (updated == null) {
            response.setStatusCode(404);
            response.setMessage("Customer not found with ID: "
                    + customerDTO.getCustomerProfile().getCustomerId());
            return ResponseEntity.status(404).body(response);
        }

        response.setCustomerProfile(updated);
        response.setStatusCode(200);
        response.setMessage("Customer Profile updated successfully");
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete customer profile by ID")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<CustomerProfileResponseDTO> deleteCustomer(
            @PathVariable Long id) {

        String message = service.deleteCustomerProfile(id);
        CustomerProfileResponseDTO response = new CustomerProfileResponseDTO();
        boolean notFound = message.contains("not found");
        response.setStatusCode(notFound ? 404 : 200);
        response.setMessage(message);
        return notFound
                ? ResponseEntity.status(404).body(response)
                : ResponseEntity.ok(response);
    }

    @Operation(summary = "Find customer by ID")
    @GetMapping("/find/{id}")
    public ResponseEntity<CustomerProfileResponseDTO> findCustomer(
            @PathVariable Long id) {

        CustomerProfile found = service.findCustomerProfileById(id);
        CustomerProfileResponseDTO response = new CustomerProfileResponseDTO();

        if (found == null) {
            response.setStatusCode(404);
            response.setMessage("Customer not found with ID: " + id);
            return ResponseEntity.status(404).body(response);
        }

        response.setCustomerProfile(found);
        response.setStatusCode(200);
        response.setMessage("Customer fetched successfully");
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Fetch all customers")
    @GetMapping("/fetchAll")
    public ResponseEntity<List<CustomerProfile>> fetchAllCustomers() {
        return ResponseEntity.ok(service.getAllCustomerProfiles());
    }

    @Operation(summary = "Fetch customers with pagination")
    @GetMapping("/fetchAllPaginated")
    public ResponseEntity<Page<CustomerProfile>> fetchAllCustomersPaginated(
            @RequestParam int pgno,
            @RequestParam int size,
            @RequestParam String sorting,
            @RequestParam boolean asc) {

        Sort sort = asc ? Sort.by(sorting).ascending()
                        : Sort.by(sorting).descending();
        Pageable pageable = PageRequest.of(pgno, size, sort);
        return ResponseEntity.ok(
                service.getAllCustomersWithPagination(pageable));
    }

    // ── Called by recommendation-service via Feign ─────────────────────────────

    @Operation(summary = "Check if customer exists — used by recommendation-service")
    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> customerExists(@PathVariable Long id) {
        CustomerProfile found = service.findCustomerProfileById(id);
        return ResponseEntity.ok(found != null);
    }

    @Operation(summary = "Update loyalty tier — called by recommendation-service")
    @PutMapping("/loyalty/{id}")
    public ResponseEntity<CustomerProfileResponseDTO> updateLoyaltyTier(
            @PathVariable Long id,
            @RequestParam int recCount) {

        CustomerProfile updated = service.updateLoyaltyTier(id, recCount);
        CustomerProfileResponseDTO response = new CustomerProfileResponseDTO();

        if (updated == null) {
            response.setStatusCode(404);
            response.setMessage("Customer not found with ID: " + id);
            return ResponseEntity.status(404).body(response);
        }

        response.setCustomerProfile(updated);
        response.setStatusCode(200);
        response.setMessage("Loyalty tier updated to: " + updated.getLoyaltyTier());
        return ResponseEntity.ok(response);
    }
}