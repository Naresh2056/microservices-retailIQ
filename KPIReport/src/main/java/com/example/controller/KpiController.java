package com.example.controller;

import com.example.client.ExceptionClient;
import com.example.client.InventoryClient;
import com.example.client.OrderClient;
import com.example.client.ReturnClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/kpi")
public class KpiController {

    @Autowired
    private OrderClient orderClient;

    @Autowired
    private ExceptionClient exceptionClient;

    @Autowired
    private ReturnClient returnClient;

    @Autowired
    private InventoryClient inventoryClient;

    // ✅ FINAL KPI SUMMARY API
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getKpiSummary() {

        Map<String, Object> kpi = new HashMap<>();

        try {
            Map<String, Object> pageResponse = orderClient.getOrders();
            List<?> content = (List<?>) pageResponse.get("content");
            kpi.put("totalOrders", content != null ? content.size() : 0);
        } catch (Exception e) {
            System.err.println("OrderClient failed: " + e.getMessage());
            kpi.put("totalOrders", 0);
        }

        try {
            List<Map<String, Object>> exceptions = exceptionClient.getAllExceptions();
            kpi.put("totalExceptions", exceptions.size());
            long openExceptions = exceptions.stream()
                    .filter(e -> "OPEN".equalsIgnoreCase((String) e.get("status")))
                    .count();
            kpi.put("openExceptions", openExceptions);
        } catch (Exception e) {
            System.err.println("ExceptionClient failed: " + e.getMessage());
            kpi.put("totalExceptions", 0);
            kpi.put("openExceptions", 0);
        }

        try {
            List<Map<String, Object>> returns = returnClient.getAllReturns();
            kpi.put("totalReturns", returns.size());
            kpi.put("approvedReturns", returns.stream().filter(r -> "APPROVED".equalsIgnoreCase((String) r.get("status"))).count());
            kpi.put("rejectedReturns", returns.stream().filter(r -> "REJECTED".equalsIgnoreCase((String) r.get("status"))).count());
            kpi.put("completedReturns", returns.stream().filter(r -> "COMPLETED".equalsIgnoreCase((String) r.get("status"))).count());
        } catch (Exception e) {
            System.err.println("ReturnClient failed: " + e.getMessage());
            kpi.put("totalReturns", 0);
            kpi.put("approvedReturns", 0);
            kpi.put("rejectedReturns", 0);
            kpi.put("completedReturns", 0);
        }

        try {
            List<Map<String, Object>> inventoryList = inventoryClient.getAllInventory();

            long stockoutCount = inventoryList.stream()
                    .filter(i -> ((Number) i.get("quantityOnHand")).intValue() == 0)
                    .count();

            long lowStockCount = inventoryList.stream()
                    .filter(i -> ((Number) i.get("quantityOnHand")).intValue() > 0 &&
                            ((Number) i.get("quantityOnHand")).intValue()
                                    < ((Number) i.get("safetyStock")).intValue())
                    .count();

            long normalStock = inventoryList.size() - stockoutCount - lowStockCount;

            kpi.put("stockouts", stockoutCount);
            kpi.put("lowStock", lowStockCount);
            kpi.put("normalStock", normalStock);  // ← add this

        } catch (Exception e) {
            System.err.println("InventoryClient failed: " + e.getMessage());
            kpi.put("stockouts", 0);
            kpi.put("lowStock", 0);
            kpi.put("normalStock", 0);
        }

        return ResponseEntity.ok(kpi);
    }
}