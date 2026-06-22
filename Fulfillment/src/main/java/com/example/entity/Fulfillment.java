package com.example.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "fulfillment")
public class Fulfillment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "instruction_id")
    private Long instructionID;

    @Column(name = "order_id", nullable = false)
    private Long orderID;

    @Column(name = "source_location_id", nullable = false)
    private Long sourceLocationID;

    @Column(name = "destination", nullable = false)
    private String destination;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(columnDefinition = "TEXT")
    private String items;

    public Long getInstructionID()                      { return instructionID; }
    public void setInstructionID(Long instructionID)    { this.instructionID = instructionID; }
    public Long getOrderID()                            { return orderID; }
    public void setOrderID(Long orderID)                { this.orderID = orderID; }
    public Long getSourceLocationID()                   { return sourceLocationID; }
    public void setSourceLocationID(Long id)            { this.sourceLocationID = id; }
    public String getDestination()                        { return destination; }
    public void setDestination(String destination)        { this.destination = destination; }
    public String getStatus()                           { return status; }
    public void setStatus(String status)                { this.status = status; }
    public String getItems()                            { return items; }
    public void setItems(String items)                  { this.items = items; }
}