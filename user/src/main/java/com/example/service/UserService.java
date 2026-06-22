package com.example.service;

import com.example.client.AuditLogClient;
import com.example.entity.User;
import com.example.repository.UserRepository;
import com.example.exception.UserNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    private final UserRepository repository;
    private final AuditLogClient auditLogClient;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository,
                       AuditLogClient auditLogClient) {
        this.repository     = repository;
        this.auditLogClient = auditLogClient;
    }

    @Transactional
    public User save(User user) {
        if (user.getStatus() == null) {
            user.setStatus("APPROVED");
        }
        User saved = repository.save(user);
        logAction("USER_CREATED", saved.getUserId(), saved.getUsername());
        return saved;
    }

    public User getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found with id " + id));
    }

    public User findByUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public Page<User> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Transactional
    public User update(Long userId, String name, String email, String phone, String role) {  // ← role added
        User existing = getById(userId);
        existing.setName(name);
        existing.setEmail(email);
        existing.setPhone(phone);
        existing.setRole(role);       // ← role added
        logAction("USER_UPDATED", userId, existing.getUsername());
        return existing;
    }

    @Transactional
    public void delete(Long id) {
        User user = getById(id);
        auditLogClient.deleteByUserId(id);
        repository.delete(user);
        logAction("USER_DELETED", id, user.getUsername());
    }

    @Transactional
    public User register(User user) {
        if (repository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        if (repository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        user.setStatus("PENDING");
        User saved = repository.save(user);
        logAction("USER_REGISTERED", saved.getUserId(), saved.getUsername());
        return saved;
    }

    public List<User> getPendingUsers() {
        return repository.findByStatus("PENDING");
    }

    @Transactional
    public void approveUser(Long id) {
        User user = getById(id);
        user.setStatus("APPROVED");
        logAction("USER_APPROVED", id, user.getUsername());
    }

    @Transactional
    public void rejectUser(Long id) {
        User user = getById(id);
        user.setStatus("REJECTED");
        logAction("USER_REJECTED", id, user.getUsername());
    }

    private void logAction(String action, Long userId, String username) {
        try {
            Map<String, String> request = new HashMap<>();
            request.put("action",   action);
            request.put("userId",   String.valueOf(userId));
            request.put("username", username);
            auditLogClient.save(request);
        } catch (Exception e) {
            System.out.println("Failed to log action: " + e.getMessage());
        }
    }
}