package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "location-service", url = "http://localhost:8095")
public interface LocationServiceClient {

    // LocationController is @RequestMapping("/location")
    // endpoint is @GetMapping("/exists/{id}")
    // full path = /location/exists/{id}
    @GetMapping("/location/exists/{id}")
    Boolean existsById(@PathVariable("id") Long id);
}