package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@FeignClient(name = "return-service", url = "http://localhost:8083")
public interface ReturnClient {

    @GetMapping("/api/fetchAllReturnAuthorizations")
    List<Map<String, Object>> getAllReturns();
}