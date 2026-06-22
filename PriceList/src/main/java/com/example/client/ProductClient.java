package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "product-service", url = "http://localhost:8084")
public interface ProductClient {

    @GetMapping("/product/find/{id}")
    Object getProductById(@PathVariable("id") Long id);
}