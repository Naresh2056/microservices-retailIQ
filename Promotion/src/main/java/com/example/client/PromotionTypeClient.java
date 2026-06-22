package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "promotiontype-service",
        url = "http://localhost:8086")
public interface PromotionTypeClient {

    @GetMapping("/promotionType/find/{id}")
    Object getPromotionTypeById(@PathVariable("id") Long id);

    @GetMapping("/promotionType/fetchAll")
    Object getAllPromotionTypes();
}