package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "customer")
public class CustomerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @NotBlank(message = "Name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Column(nullable = false, unique = true)
    private String email;

    @Column
    private String loyaltyTier;

    @Column
    private String preferences;

    public CustomerProfile() {}

    public CustomerProfile(String name, String email,
                           String loyaltyTier, String preferences) {
        this.name = name;
        this.email = email;
        this.loyaltyTier = loyaltyTier;
        this.preferences = preferences;
    }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getLoyaltyTier() { return loyaltyTier; }
    public void setLoyaltyTier(String loyaltyTier) { this.loyaltyTier = loyaltyTier; }

    public String getPreferences() { return preferences; }
    public void setPreferences(String preferences) { this.preferences = preferences; }

    @Override
    public String toString() {
        return "CustomerProfile [customerId=" + customerId +
                ", name=" + name + ", email=" + email +
                ", loyaltyTier=" + loyaltyTier +
                ", preferences=" + preferences + "]";
    }
}