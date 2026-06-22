package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@FeignClient(name = "exception-service", url = "http://localhost:80")
public interface ExceptionClient {

    @GetMapping("/api/fetchAllExceptionEvents")
    List<Map<String, Object>> getAllExceptions();
}