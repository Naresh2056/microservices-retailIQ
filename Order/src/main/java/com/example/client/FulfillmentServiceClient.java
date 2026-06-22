package com.example.client;

import com.example.dto.FulfillmentRequestDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "fulfillment-service", url = "http://localhost:8180")
public interface FulfillmentServiceClient {

    @PostMapping("/fulfillment/create")
    void createFulfillment(@RequestBody FulfillmentRequestDTO dto);
}
