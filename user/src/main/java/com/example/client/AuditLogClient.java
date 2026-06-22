package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@FeignClient(name = "auditlog-service", url = "http://localhost:8083")
public interface AuditLogClient {

    @PostMapping("/auditlog/save")
    Object save(@RequestBody Map<String, String> request);

    @DeleteMapping("/auditlog/deleteByUserId/{userId}")
    String deleteByUserId(@PathVariable("userId") Long userId);


}