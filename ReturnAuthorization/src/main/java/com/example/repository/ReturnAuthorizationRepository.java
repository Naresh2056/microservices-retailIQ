package com.example.repository;

import com.example.entity.ReturnAuthorization;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReturnAuthorizationRepository
        extends JpaRepository<ReturnAuthorization, Long> {

    // ✅ MICRO-SERVICE SAFE (NO Order entity)
    boolean existsByOrderIdAndSku(Integer orderId, String sku);

}