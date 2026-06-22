package org.example.service;

import org.example.dto.LocationResponseDto;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "location-service",url = "http://localhost:8095")
public interface LocationServiceClient {
    @GetMapping("/location/api/find/{id}")
    LocationResponseDto locationById(@PathVariable Long id);
}
