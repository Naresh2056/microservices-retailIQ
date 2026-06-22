package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "CUSTOMERPROFILE-SERVICE", url = "http://localhost:8097")
public interface CustomerServiceClient {
    @GetMapping("/api/customer/find/{id}")
    Object getCustomerById(@PathVariable Long id);
}