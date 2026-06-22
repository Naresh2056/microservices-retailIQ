package com.example.repository;

import com.example.entity.Fulfillment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface FulfillmentRepository
        extends JpaRepository<Fulfillment, Long> {
    List<Fulfillment> findByOrderID(Long orderID);
    List<Fulfillment> findByStatus(String status);
}