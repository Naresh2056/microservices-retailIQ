package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "product-service", url = "http://localhost:8084")
public interface ProductServiceClient {

    // Full path is /product/exists/{sku}
    @GetMapping("/product/exists/{sku}")
    Boolean existsBySku(@PathVariable("sku") String sku);
}