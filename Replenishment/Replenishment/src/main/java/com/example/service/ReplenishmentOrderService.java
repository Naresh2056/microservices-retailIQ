package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.client.LocationServiceClient;
import com.example.client.ProductServiceClient;
import com.example.entity.ReplenishmentOrder;
import com.example.repository.ReplenishmentOrderRepository;

@Service
public class ReplenishmentOrderService {

    @Autowired
    private ReplenishmentOrderRepository orderRepository;

    @Autowired
    private ProductServiceClient productServiceClient;

    @Autowired
    private LocationServiceClient locationServiceClient;

 /*   @Autowired
    private ForecastServiceClient forecastServiceClient;*/

    // ── Helpers ────────────────────────────────────────────────────────────────

    private boolean productExists(String sku) {
        try {
            Boolean exists = productServiceClient.existsBySku(sku);
            System.out.println("productExists(" + sku + ") = " + exists);
            return Boolean.TRUE.equals(exists);
        } catch (Exception e) {
            System.out.println("product-service unavailable: " + e.getMessage());
            return false;
        }
    }

    private boolean locationExists(Long locationId) {
        try {
            Boolean exists = locationServiceClient.existsById(locationId);
            System.out.println("locationExists(" + locationId + ") = " + exists);
            return Boolean.TRUE.equals(exists);
        } catch (Exception e) {
            System.out.println("location-service unavailable: " + e.getMessage());
            return false;
        }
    }

   /* private ForecastModel getForecast(Long forecastId) {
        try {
            ForecastModel forecast = forecastServiceClient.getForecastById(forecastId);
            System.out.println("getForecast(" + forecastId + ") = " + forecast);
            return forecast;
        } catch (Exception e) {
            System.out.println("forecast-service unavailable: " + e.getMessage());
            return null;
        }
    }*/

    // ── Add ────────────────────────────────────────────────────────────────────

    public ReplenishmentOrder addReplenishmentOrder(ReplenishmentOrder order) {
        if (order.getSku() == null || order.getSku().isBlank()
                || order.getFromLocationId() == null
                || order.getToLocationId() == null) {
            return null;
        }

        // Validate SKU via product-service
        if (!productExists(order.getSku())) return null;

        // Validate fromLocationId and toLocationId via location-service
        if (!locationExists(order.getFromLocationId())) return null;
        if (!locationExists(order.getToLocationId())) return null;

        order.setReplenishmentId(null);
        order.setStatus("CREATED");
        return orderRepository.save(order);
    }

    // ── Update ─────────────────────────────────────────────────────────────────

    public ReplenishmentOrder updateReplenishmentOrder(ReplenishmentOrder order) {
        Long id = order.getReplenishmentId();
        if (id == null || !orderRepository.existsById(id)) return null;

        ReplenishmentOrder existing = orderRepository.findById(id).orElse(null);
        if (existing == null) return null;

        // Validate SKU and locations on update too
        if (!productExists(order.getSku())) return null;
        if (!locationExists(order.getFromLocationId())) return null;
        if (!locationExists(order.getToLocationId())) return null;

        existing.setSku(order.getSku());
        existing.setFromLocationId(order.getFromLocationId());
        existing.setToLocationId(order.getToLocationId());
        existing.setQuantity(order.getQuantity());

        if (order.getStatus() != null && !order.getStatus().isBlank()) {
            existing.setStatus(order.getStatus());
        }

        return orderRepository.save(existing);
    }

    // ── Delete ─────────────────────────────────────────────────────────────────

    public String deleteReplenishmentOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            return "Replenishment order with ID " + id + " not found.";
        }
        orderRepository.deleteById(id);
        return "Replenishment order deleted successfully";
    }

    // ── Find by ID ─────────────────────────────────────────────────────────────

    public ReplenishmentOrder findReplenishmentOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    // ── Find by Status ─────────────────────────────────────────────────────────

    public List<ReplenishmentOrder> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    // ── Fetch All ──────────────────────────────────────────────────────────────

    public List<ReplenishmentOrder> fetchAll() {
        return orderRepository.findAll();
    }

    // ── Paginated ──────────────────────────────────────────────────────────────

    public Page<ReplenishmentOrder> getAllOrdersWithPagination(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }

}