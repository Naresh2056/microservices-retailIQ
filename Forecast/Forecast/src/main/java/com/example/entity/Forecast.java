package com.example.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "forecast")
public class Forecast {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long forecastId;

    @Column(nullable = false)
    private String sku;

    @Column(nullable = false)
    private Long locationId;

    @Column(nullable = false)
    private String period;

    @Column(nullable = false)
    private Integer forecastQty;

    private LocalDateTime generatedAt;

    public Forecast() {}

    public Long getForecastId() { return forecastId; }
    public void setForecastId(Long forecastId) { this.forecastId = forecastId; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public Long getLocationId() { return locationId; }
    public void setLocationId(Long locationId) { this.locationId = locationId; }
    public String getPeriod() { return period; }
    public void setPeriod(String period) { this.period = period; }
    public Integer getForecastQty() { return forecastQty; }
    public void setForecastQty(Integer forecastQty) { this.forecastQty = forecastQty; }
    public LocalDateTime getGeneratedAt() { return generatedAt; }
    public void setGeneratedAt(LocalDateTime generatedAt) { this.generatedAt = generatedAt; }

    @Override
    public String toString() {
        return "Forecast [forecastId=" + forecastId +
                ", sku=" + sku +
                ", locationId=" + locationId +
                ", period=" + period +
                ", forecastQty=" + forecastQty +
                ", generatedAt=" + generatedAt + "]";
    }
}