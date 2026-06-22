package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ReturnAuthorization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long rmaId;

    // ✅ MICRO-SERVICE CHANGE
    private Integer orderId;

    private String sku;
    private String reason;
    private String status;

    public ReturnAuthorization() {}

    public Long getRmaId() {
        return rmaId;
    }

    public void setRmaId(Long rmaId) {
        this.rmaId = rmaId;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}