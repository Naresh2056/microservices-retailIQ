package com.example.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.example.client.LocationServiceClient;
import com.example.client.ProductServiceClient;
import com.example.entity.Forecast;
import com.example.repository.ForecastRepository;

@Service
public class ForecastService {

    @Autowired
    private ForecastRepository forecastRepository;

    @Autowired
    private ProductServiceClient productServiceClient;

    @Autowired
    private LocationServiceClient locationServiceClient;

    // ── Add ───────────────────────────────────────────────────────────────────
    public Forecast addForecast(Forecast forecast) {

        // Validate SKU via Feign
        try {
            Boolean skuExists = productServiceClient.existsBySku(forecast.getSku());
            if (skuExists == null || !skuExists) {
                throw new RuntimeException(
                        "Product not found with SKU: " + forecast.getSku());
            }
        } catch (Exception e) {
            if (e.getMessage() != null && e.getMessage().contains("Product not found")) {
                throw e;
            }
            System.out.println("Warning: Could not validate SKU via Feign: "
                    + e.getMessage());
        }

        // Validate LocationId via Feign
        try {
            Boolean locationExists =
                    locationServiceClient.existsById(forecast.getLocationId());
            if (locationExists == null || !locationExists) {
                throw new RuntimeException(
                        "Location not found with ID: " + forecast.getLocationId());
            }
        } catch (Exception e) {
            if (e.getMessage() != null && e.getMessage().contains("Location not found")) {
                throw e;
            }
            System.out.println("Warning: Could not validate LocationId via Feign: "
                    + e.getMessage());
        }

        forecast.setGeneratedAt(LocalDateTime.now());
        return forecastRepository.save(forecast);
    }

    // ── Update ────────────────────────────────────────────────────────────────
    public Forecast updateForecast(Forecast forecast) {

        Long id = forecast.getForecastId();
        if (id == null || !forecastRepository.existsById(id)) {
            return null;
        }

        Forecast existing = forecastRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setSku(forecast.getSku());
        existing.setLocationId(forecast.getLocationId());
        existing.setPeriod(forecast.getPeriod());
        existing.setForecastQty(forecast.getForecastQty());
        existing.setGeneratedAt(LocalDateTime.now());

        return forecastRepository.save(existing);
    }

    // ── Safety stock calculation ───────────────────────────────────────────────
    public int calculateSafetyStock(Long forecastId) {
        Forecast f = findForecastById(forecastId);
        if (f == null) return 0;
        return (int) (f.getForecastQty() * 0.2);
    }

    // ── Delete ────────────────────────────────────────────────────────────────
    public String deleteForecast(Long forecastId) {
        if (!forecastRepository.existsById(forecastId)) {
            return "Forecast not found with ID: " + forecastId;
        }
        forecastRepository.deleteById(forecastId);
        return "Forecast deleted successfully";
    }

    // ── Find by ID ────────────────────────────────────────────────────────────
    public Forecast findForecastById(Long forecastId) {
        return forecastRepository.findById(forecastId).orElse(null);
    }

    // ── Find all ──────────────────────────────────────────────────────────────
    public List<Forecast> getAllForecasts() {
        return forecastRepository.findAll();
    }

    // ── Find all paginated ────────────────────────────────────────────────────
    public Page<Forecast> getForecastsPaginated(int page, int size,
                                                 String sortBy, String direction) {
        size = Math.min(size, 50);
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return forecastRepository.findAll(pageable);
    }
}