package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@FeignClient(name = "order-service", url = "http://localhost:8098")
public interface OrderClient {
    @GetMapping("/order/fetchAll")
    Map<String, Object> getOrders();  // Page response is a Map
}