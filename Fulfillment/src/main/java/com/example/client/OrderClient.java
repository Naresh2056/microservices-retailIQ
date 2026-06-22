package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "order-service", url = "http://localhost:8098")
public interface OrderClient {

    @GetMapping("/order/find/{id}")
    Object getOrderById(@PathVariable("id") Long id);
}
