package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(
        name = "product",
        uniqueConstraints = @UniqueConstraint(columnNames = "sku")
)
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long productId;

    @NotBlank(message = "SKU is required")
    @Size(min = 2, max = 50, message = "SKU must be between 2 and 50 characters")
    @Column(nullable = false, unique = true)
    private String sku;

    @NotBlank(message = "Product name is required")
    @Size(min = 2, max = 200, message = "Product name must be between 2 and 200 characters")
    @Column(name = "name")
    private String name;

    @NotBlank(message = "Category is required")
    @Size(max = 100, message = "Category must not exceed 100 characters")
    @Column(name = "category")
    private String category;

    @Size(max = 500, message = "Attributes must not exceed 500 characters")
    @Column(name = "attributes")
    private String attributes;

    public Long getProductId()                   { return productId; }
    public void setProductId(Long productId)     { this.productId = productId; }
    public String getSku()                       { return sku; }
    public void setSku(String sku)               { this.sku = sku; }
    public String getName()                      { return name; }
    public void setName(String name)             { this.name = name; }
    public String getCategory()                  { return category; }
    public void setCategory(String category)     { this.category = category; }
    public String getAttributes()                { return attributes; }
    public void setAttributes(String attributes) { this.attributes = attributes; }
}