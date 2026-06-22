package com.example.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long orderID;

    @Column(name = "customer_id", nullable = false)
    private Long customerID;

    @Column(name = "channel", nullable = false)
    private String channel;

    @Column(name = "order_date", nullable = false)
    private LocalDateTime orderDate;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "total_amount", nullable = false)
    private double totalAmount;

    @Column(name = "sku")
    private String sku;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "inventory_id")
    private Integer inventoryId;

    @Column(name = "destination")
    private String destination;

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getInventoryId() {
        return inventoryId;
    }

    public void setInventoryId(Integer inventoryId) {
        this.inventoryId = inventoryId;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Long getOrderID()                        { return orderID; }
    public void setOrderID(Long orderID)            { this.orderID = orderID; }
    public Long getCustomerID()                     { return customerID; }
    public void setCustomerID(Long customerID)      { this.customerID = customerID; }
    public String getChannel()                      { return channel; }
    public void setChannel(String channel)          { this.channel = channel; }
    public LocalDateTime getOrderDate()             { return orderDate; }
    public void setOrderDate(LocalDateTime date)    { this.orderDate = date; }
    public String getStatus()                       { return status; }
    public void setStatus(String status)            { this.status = status; }
    public double getTotalAmount()                  { return totalAmount; }
    public void setTotalAmount(double totalAmount)  { this.totalAmount = totalAmount; }
}