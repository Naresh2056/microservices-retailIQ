package com.example.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.dto.ForecastDTO;
import com.example.dto.ForecastResponseDTO;
import com.example.entity.Forecast;
import com.example.service.ForecastService;

@RestController
@RequestMapping("/forecast")
public class ForecastController {

    @Autowired
    private ForecastService service;

    @PostMapping("/add")
    public ResponseEntity<ForecastResponseDTO> addForecast(
            @RequestBody ForecastDTO forecastDTO) {

        System.out.println("=== ADD FORECAST ===");
        if (forecastDTO == null || forecastDTO.getForecast() == null) {
            ForecastResponseDTO err = new ForecastResponseDTO();
            err.setStatusCode(400);
            err.setMessage("Request body missing forecast");
            return ResponseEntity.badRequest().body(err);
        }
        try {
            Forecast saved = service.addForecast(forecastDTO.getForecast());
            ForecastResponseDTO response = new ForecastResponseDTO();
            response.setForecast(saved);
            response.setStatusCode(201);
            response.setMessage("Forecast added successfully");
            return ResponseEntity.status(201).body(response);
        } catch (Exception e) {
            ForecastResponseDTO err = new ForecastResponseDTO();
            err.setStatusCode(500);
            err.setMessage("Error: " + e.getMessage());
            return ResponseEntity.internalServerError().body(err);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<ForecastResponseDTO> updateForecast(
            @RequestBody ForecastDTO forecastDTO) {

        if (forecastDTO == null || forecastDTO.getForecast() == null) {
            ForecastResponseDTO err = new ForecastResponseDTO();
            err.setStatusCode(400);
            err.setMessage("Request body missing forecast");
            return ResponseEntity.badRequest().body(err);
        }
        try {
            Forecast updated = service.updateForecast(forecastDTO.getForecast());
            ForecastResponseDTO response = new ForecastResponseDTO();
            if (updated == null) {
                response.setStatusCode(404);
                response.setMessage("Forecast not found with ID: " +
                        forecastDTO.getForecast().getForecastId());
                return ResponseEntity.status(404).body(response);
            }
            response.setForecast(updated);
            response.setStatusCode(200);
            response.setMessage("Forecast updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ForecastResponseDTO err = new ForecastResponseDTO();
            err.setStatusCode(500);
            err.setMessage("Error: " + e.getMessage());
            return ResponseEntity.internalServerError().body(err);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ForecastResponseDTO> deleteForecast(@PathVariable Long id) {
        try {
            String message = service.deleteForecast(id);
            ForecastResponseDTO response = new ForecastResponseDTO();
            boolean notFound = message.contains("not found");
            response.setStatusCode(notFound ? 404 : 200);
            response.setMessage(message);
            return notFound
                    ? ResponseEntity.status(404).body(response)
                    : ResponseEntity.ok(response);
        } catch (Exception e) {
            ForecastResponseDTO err = new ForecastResponseDTO();
            err.setStatusCode(500);
            err.setMessage("Error: " + e.getMessage());
            return ResponseEntity.internalServerError().body(err);
        }
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<ForecastResponseDTO> findForecast(@PathVariable Long id) {
        Forecast found = service.findForecastById(id);
        ForecastResponseDTO response = new ForecastResponseDTO();
        if (found == null) {
            response.setStatusCode(404);
            response.setMessage("Forecast not found with ID: " + id);
            return ResponseEntity.status(404).body(response);
        }
        response.setForecast(found);
        response.setStatusCode(200);
        response.setMessage("Forecast fetched successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/fetchAll")
    public ResponseEntity<List<Forecast>> fetchAllForecasts() {
        return ResponseEntity.ok(service.getAllForecasts());
    }

    @GetMapping("/fetch")
    public ResponseEntity<Page<Forecast>> fetchForecastsPaginated(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortBy,
            @RequestParam String direction) {
        return ResponseEntity.ok(
                service.getForecastsPaginated(page, size, sortBy, direction));
    }

    @GetMapping("/safetyStock/{id}")
    public ResponseEntity<ForecastResponseDTO> getSafetyStock(@PathVariable Long id) {
        Forecast found = service.findForecastById(id);
        ForecastResponseDTO response = new ForecastResponseDTO();
        if (found == null) {
            response.setStatusCode(404);
            response.setMessage("Forecast not found with ID: " + id);
            return ResponseEntity.status(404).body(response);
        }
        int safetyStock = service.calculateSafetyStock(id);
        response.setForecast(found);
        response.setStatusCode(200);
        response.setMessage("Safety stock: " + safetyStock);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/internal/{id}")
    public ResponseEntity<Forecast> getForecastInternal(@PathVariable Long id) {
        Forecast found = service.findForecastById(id);
        if (found == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(found);
    }
}