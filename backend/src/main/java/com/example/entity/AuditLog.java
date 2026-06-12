package com.example.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long auditId;

    private String action;
    private LocalDateTime timestamp;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"password", "status", "email", "phone"})
    private User user;

    public Long getAuditId()                   { return auditId; }
    public void setAuditId(Long auditId)       { this.auditId = auditId; }
    public String getAction()                  { return action; }
    public void setAction(String action)       { this.action = action; }
    public LocalDateTime getTimestamp()        { return timestamp; }
    public void setTimestamp(LocalDateTime ts) { this.timestamp = ts; }
    public User getUser()                      { return user; }
    public void setUser(User user)             { this.user = user; }
}