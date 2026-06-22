package com.example.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "replenishment_order")
public class ReplenishmentOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long replenishmentId;

    @Column(nullable = false)
    private String sku;

    @Column(nullable = false)
    private Long fromLocationId;

    @Column(nullable = false)
    private Long toLocationId;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private String status;

    public ReplenishmentOrder() {}

    public Long getReplenishmentId() { return replenishmentId; }
    public void setReplenishmentId(Long replenishmentId) { this.replenishmentId = replenishmentId; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public Long getFromLocationId() { return fromLocationId; }
    public void setFromLocationId(Long fromLocationId) { this.fromLocationId = fromLocationId; }
    public Long getToLocationId() { return toLocationId; }
    public void setToLocationId(Long toLocationId) { this.toLocationId = toLocationId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "ReplenishmentOrder [replenishmentId=" + replenishmentId +
                ", sku=" + sku +
                ", fromLocationId=" + fromLocationId +
                ", toLocationId=" + toLocationId +
                ", quantity=" + quantity +
                ", status=" + status + "]";
    }
}