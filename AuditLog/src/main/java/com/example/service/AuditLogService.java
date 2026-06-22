package com.example.service;

import com.example.entity.AuditLog;
import com.example.repository.AuditLogRepository;
import com.example.exception.AuditLogListEmptyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuditLogService {

    private final AuditLogRepository repository;

    public AuditLogService(AuditLogRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public AuditLog save(String action, Long userId, String username) {
        AuditLog log = new AuditLog();
        log.setAction(action);
        log.setUserId(userId);
        log.setUsername(username);
        log.setTimestamp(LocalDateTime.now());
        return repository.save(log);
    }

    // ✅ Return empty list instead of throwing exception
    public List<AuditLog> getAllLogs() {
        return repository.findAll();
    }

    public List<AuditLog> getLogsByUserId(Long userId) {
        return repository.findByUserId(userId);
    }

    public Page<AuditLog> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Transactional
    public void deleteByUserId(Long userId) {
        repository.deleteByUserId(userId);
    }
}