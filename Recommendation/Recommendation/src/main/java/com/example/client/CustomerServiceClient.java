package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "customerprofile-service",url="http://localhost:8097")
public interface CustomerServiceClient {

    // Controller is @RequestMapping("/customer") — NOT /api/customer
    @GetMapping("/api/customer/exists/{id}")
    Boolean customerExists(@PathVariable("id") Long id);

    @PutMapping("/api/customer/loyalty/{id}")
    void updateLoyaltyTier(
            @PathVariable("id") Long id,
            @RequestParam("recCount") int recCount);
}