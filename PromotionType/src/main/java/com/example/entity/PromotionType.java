package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "promotion_type")
public class PromotionType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "promotion_type_id")
    private Long promotionTypeId;

    @NotBlank(message = "Promotion type name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    public Long getPromotionTypeId()        { return promotionTypeId; }
    public void setPromotionTypeId(Long id) { this.promotionTypeId = id; }
    public String getName()                 { return name; }
    public void setName(String name)        { this.name = name; }
}