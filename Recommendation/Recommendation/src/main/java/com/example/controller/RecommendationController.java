package com.example.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.dto.RecommendationDTO;
import com.example.dto.RecommendationResponseDTO;
import com.example.entity.Recommendation;
import com.example.service.RecommendationService;

@RestController
@RequestMapping("/recommendation")
public class RecommendationController {

    @Autowired
    private RecommendationService service;

    @PostMapping("/add")
    public ResponseEntity<RecommendationResponseDTO> add(
            @RequestBody RecommendationDTO recommendationDTO) {

        System.out.println("=== ADD RECOMMENDATION ===");

        if (recommendationDTO == null || recommendationDTO.getRecommendation() == null) {
            RecommendationResponseDTO err = new RecommendationResponseDTO();
            err.setStatusCode(400);
            err.setMessage("Request body missing recommendation");
            return ResponseEntity.badRequest().body(err);
        }

        try {
            Recommendation saved = service.addRecommendation(
                    recommendationDTO.getRecommendation());

            RecommendationResponseDTO response = new RecommendationResponseDTO();
            if (saved == null) {
                response.setStatusCode(404);
                response.setMessage("Customer not found with ID: "
                        + recommendationDTO.getRecommendation().getCustomerId());
                return ResponseEntity.status(404).body(response);
            }
            response.setRecommendation(saved);
            response.setStatusCode(201);
            response.setMessage("Recommendation added successfully");
            return ResponseEntity.status(201).body(response);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            RecommendationResponseDTO err = new RecommendationResponseDTO();
            err.setStatusCode(500);
            err.setMessage("Error: " + e.getMessage());
            return ResponseEntity.internalServerError().body(err);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<RecommendationResponseDTO> update(
            @RequestBody RecommendationDTO recommendationDTO) {

        if (recommendationDTO == null || recommendationDTO.getRecommendation() == null) {
            RecommendationResponseDTO err = new RecommendationResponseDTO();
            err.setStatusCode(400);
            err.setMessage("Request body missing recommendation");
            return ResponseEntity.badRequest().body(err);
        }

        try {
            Recommendation updated = service.updateRecommendation(
                    recommendationDTO.getRecommendation());
            RecommendationResponseDTO response = new RecommendationResponseDTO();
            if (updated == null) {
                response.setStatusCode(404);
                response.setMessage("Recommendation not found with ID: "
                        + recommendationDTO.getRecommendation().getRecId());
                return ResponseEntity.status(404).body(response);
            }
            response.setRecommendation(updated);
            response.setStatusCode(200);
            response.setMessage("Recommendation updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            RecommendationResponseDTO err = new RecommendationResponseDTO();
            err.setStatusCode(500);
            err.setMessage("Error: " + e.getMessage());
            return ResponseEntity.internalServerError().body(err);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<RecommendationResponseDTO> deleteRecommendation(
            @PathVariable Long id) {

        try {
            String message = service.deleteRecommendation(id);
            RecommendationResponseDTO response = new RecommendationResponseDTO();
            boolean notFound = message.contains("not found");
            response.setStatusCode(notFound ? 404 : 200);
            response.setMessage(message);
            return notFound
                    ? ResponseEntity.status(404).body(response)
                    : ResponseEntity.ok(response);
        } catch (Exception e) {
            RecommendationResponseDTO err = new RecommendationResponseDTO();
            err.setStatusCode(500);
            err.setMessage("Error: " + e.getMessage());
            return ResponseEntity.internalServerError().body(err);
        }
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<RecommendationResponseDTO> findById(
            @PathVariable Long id) {

        Recommendation found = service.findRecommendationById(id);
        RecommendationResponseDTO response = new RecommendationResponseDTO();
        if (found == null) {
            response.setStatusCode(404);
            response.setMessage("Recommendation not found with ID: " + id);
            return ResponseEntity.status(404).body(response);
        }
        response.setRecommendation(found);
        response.setStatusCode(200);
        response.setMessage("Recommendation fetched successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Recommendation>> getByCustomer(
            @PathVariable Long customerId) {
        return ResponseEntity.ok(
                service.findRecommendationsByCustomerId(customerId));
    }

    @GetMapping("/fetchAll")
    public ResponseEntity<List<Recommendation>> fetchAllRecommendations() {
        return ResponseEntity.ok(service.getAllRecommendations());
    }

    @GetMapping("/fetchAllPaginated")
    public ResponseEntity<Page<Recommendation>> fetchAll(
            @RequestParam int pgno,
            @RequestParam int size,
            @RequestParam String sorting,
            @RequestParam boolean asc) {

        Sort sort = asc ? Sort.by(sorting).ascending()
                        : Sort.by(sorting).descending();
        Pageable pageable = PageRequest.of(pgno, size, sort);
        return ResponseEntity.ok(
                service.getAllRecommendationsWithPagination(pageable));
    }

    @PostMapping("/generate/{customerId}")
    public ResponseEntity<RecommendationResponseDTO> generate(
            @PathVariable Long customerId,
            @RequestBody List<String> skuList) {

        Recommendation generated = service.generateRecommendation(
                customerId, skuList);
        RecommendationResponseDTO response = new RecommendationResponseDTO();
        if (generated == null) {
            response.setStatusCode(404);
            response.setMessage("Customer not found with ID: " + customerId);
            return ResponseEntity.status(404).body(response);
        }
        response.setRecommendation(generated);
        response.setStatusCode(201);
        response.setMessage("Recommendation generated successfully");
        return ResponseEntity.status(201).body(response);
    }
}