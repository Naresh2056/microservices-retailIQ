package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "name")
    private String name;

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    @Column(name = "username", unique = true)
    private String username;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    @Column(name = "password")
    private String password;

    @Email(message = "Email must be valid")
    @Column(name = "email")
    private String email;

    @Pattern(regexp = "^[0-9]{10}$|^$", message = "Phone must be 10 digits")
    @Column(name = "phone")
    private String phone;

    @Column(name = "status")
    private String status;

    @NotBlank(message = "Role is required")
    @Pattern(
            regexp = "ADMIN|USER|STORE_ASSOCIATE|ECOMMERCE_MANAGER|INVENTORY_PLANNER|FULFILLMENT_MANAGER|CUSTOMER_SERVICE_AGENT|MARKETING_MANAGER",
            message = "Invalid role"
    )
    @Column(name = "role")
    private String role;

    public Long getUserId()                  { return userId; }
    public void setUserId(Long userId)       { this.userId = userId; }
    public String getName()                  { return name; }
    public void setName(String name)         { this.name = name; }
    public String getUsername()              { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword()              { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getEmail()                 { return email; }
    public void setEmail(String email)       { this.email = email; }
    public String getPhone()                 { return phone; }
    public void setPhone(String phone)       { this.phone = phone; }
    public String getStatus()                { return status; }
    public void setStatus(String status)     { this.status = status; }
    public String getRole()                  { return role; }
    public void setRole(String role)         { this.role = role; }
}