package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "order-service", url = "http://localhost:8098")
public interface OrderClient {

    @GetMapping("/order/find/{id}")
    Object getOrderById(@PathVariable("id") int id);
}