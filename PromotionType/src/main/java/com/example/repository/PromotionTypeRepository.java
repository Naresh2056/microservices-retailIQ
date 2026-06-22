package com.example.repository;

import com.example.entity.PromotionType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PromotionTypeRepository extends JpaRepository<PromotionType, Long> {
    Optional<PromotionType> findByName(String name);
}