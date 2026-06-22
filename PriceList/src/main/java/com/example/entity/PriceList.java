package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "price_list")
public class PriceList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "price_list_id")
    private Long priceListId;

    @NotBlank(message = "Currency is required")
    @Size(min = 3, max = 3, message = "Currency must be a 3-letter code e.g. USD, INR")
    @Column(name = "currency")
    private String currency;

    @Min(value = 0, message = "Price must be zero or greater")
    @Column(name = "price")
    private double price;

    @NotNull(message = "Effective from date is required")
    @Column(name = "effective_from")
    private LocalDateTime effectiveFrom;

    @Column(name = "effective_to")
    private LocalDateTime effectiveTo;

    @NotNull(message = "Product ID is required")
    @Column(name = "product_id")
    private Long productId;

    public Long getPriceListId()                        { return priceListId; }
    public void setPriceListId(Long priceListId)        { this.priceListId = priceListId; }
    public String getCurrency()                         { return currency; }
    public void setCurrency(String currency)            { this.currency = currency; }
    public double getPrice()                            { return price; }
    public void setPrice(double price)                  { this.price = price; }
    public LocalDateTime getEffectiveFrom()             { return effectiveFrom; }
    public void setEffectiveFrom(LocalDateTime ef)      { this.effectiveFrom = ef; }
    public LocalDateTime getEffectiveTo()               { return effectiveTo; }
    public void setEffectiveTo(LocalDateTime et)        { this.effectiveTo = et; }
    public Long getProductId()                          { return productId; }
    public void setProductId(Long productId)            { this.productId = productId; }
}