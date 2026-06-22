package com.example.feign;

import com.example.dto.NotificationRequestDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "NOTIFICATION")
public interface NotificationFeignClient {

    @PostMapping("/api/addNotification")
    void createNotification(@RequestBody NotificationRequestDTO dto);
}