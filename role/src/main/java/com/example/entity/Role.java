package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "role")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id")
    private Long roleId;

    @NotBlank(message = "Role name is required")
    @Size(min = 2, max = 100, message = "Role name must be between 2 and 100 characters")
    @Column(name = "name", unique = true, nullable = false)
    private String name;

    public Long getRoleId()           { return roleId; }
    public void setRoleId(Long id)    { this.roleId = id; }
    public String getName()           { return name; }
    public void setName(String name)  { this.name = name; }
}