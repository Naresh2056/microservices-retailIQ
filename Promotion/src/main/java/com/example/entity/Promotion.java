package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "promotion")
public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "promotion_id")
    private Long promotionId;

    @NotBlank(message = "Promotion name is required")
    @Size(min = 2, max = 100, message = "Promotion name must be between 2 and 100 characters")
    @Column(name = "name")
    private String name;

    @NotBlank(message = "Promotion type is required")
    @Size(max = 50, message = "Type must not exceed 50 characters")
    @Column(name = "type")
    private String type;

    @Size(max = 500, message = "Rules must not exceed 500 characters")
    @Column(name = "rules")
    private String rules;

    @NotBlank(message = "Validity is required")
    @Size(max = 100, message = "Validity must not exceed 100 characters")
    @Column(name = "validity")
    private String validity;

    @NotNull(message = "Promotion type ID is required")
    @Column(name = "promotion_type_id")
    private Long promotionTypeId;

    public Long getPromotionId()                    { return promotionId; }
    public void setPromotionId(Long promotionId)    { this.promotionId = promotionId; }
    public String getName()                         { return name; }
    public void setName(String name)                { this.name = name; }
    public String getType()                         { return type; }
    public void setType(String type)                { this.type = type; }
    public String getRules()                        { return rules; }
    public void setRules(String rules)              { this.rules = rules; }
    public String getValidity()                     { return validity; }
    public void setValidity(String validity)        { this.validity = validity; }
    public Long getPromotionTypeId()                { return promotionTypeId; }
    public void setPromotionTypeId(Long id)         { this.promotionTypeId = id; }
}