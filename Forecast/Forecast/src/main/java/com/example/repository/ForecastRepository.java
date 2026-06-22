package com.example.repository;

import com.example.entity.Forecast;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ForecastRepository extends JpaRepository<Forecast, Long> {
    List<Forecast> findBySku(String sku);
    List<Forecast> findByLocationId(Long locationId);
    Forecast findBySkuAndLocationId(String sku, Long locationId);
}