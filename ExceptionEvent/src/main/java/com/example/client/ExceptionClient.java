package com.example.client;

import com.example.entity.ExceptionEvent;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "exception-service",
        url = "http://localhost:8082"
)
public interface ExceptionClient {

    @PostMapping("/api/internal/createException")
    void createException(@RequestBody ExceptionEvent event);
}
