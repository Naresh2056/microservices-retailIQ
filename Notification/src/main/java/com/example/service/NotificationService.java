package com.example.service;

import com.example.entity.Notification;
import com.example.exception.ResourceNotFoundException;
import com.example.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    // ── CRUD ──────────────────────────────────────────────

    public Notification save(Notification n) {
        if (n.getCreatedDate() == null) n.setCreatedDate(LocalDateTime.now());
        if (n.getStatus() == null) n.setStatus("NEW");
        if (n.getDeliveryChannel() == null) n.setDeliveryChannel("IN_APP");
        return repository.save(n);
    }

    public Notification update(Notification n) {
        return repository.save(n);
    }

    public Notification getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Notification not found with id: " + id));
    }

    public List<Notification> getAll() {
        return repository.findAll();
    }

    public Page<Notification> getAllWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findAll(pageable);
    }

    public Notification delete(Long id) {
        Notification n = getById(id);
        repository.deleteById(id);
        return n;
    }

    // ── READ / UNREAD ──────────────────────────────────────

    public List<Notification> getUnreadAlerts(Long userId) {
        return repository.findByUserIdAndReadFlagFalse(userId);
    }

    public Notification markAsRead(Long notificationId) {
        Notification n = getById(notificationId);
        n.setReadFlag(true);
        n.setStatus("READ");
        n.setReadAt(LocalDateTime.now());
        return repository.save(n);
    }

    public long countUnread(Long userId) {
        return repository.countByUserIdAndReadFlagFalse(userId);
    }

    // ── FILTER BY CATEGORY ────────────────────────────────

    public List<Notification> getByCategory(String category) {
        return repository.findByCategory(category);
    }

    public List<Notification> getByUserAndCategory(Long userId, String category) {
        return repository.findByUserIdAndCategory(userId, category);
    }

    // ── FILTER BY STATUS ──────────────────────────────────

    public List<Notification> getByStatus(String status) {
        return repository.findByStatus(status);
    }

    public List<Notification> getByUserAndStatus(Long userId, String status) {
        return repository.findByUserIdAndStatus(userId, status);
    }

    // ── FILTER BY USER ────────────────────────────────────

    public List<Notification> getByUser(Long userId) {
        return repository.findByUserId(userId);
    }

    public Page<Notification> getByUserWithPagination(Long userId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findByUserId(userId, pageable);
    }

    // ── DELIVERY TRACKING ─────────────────────────────────

    public Notification markAsDelivered(Long notificationId) {
        Notification n = getById(notificationId);
        n.setDelivered(true);
        n.setDeliveredAt(LocalDateTime.now());
        return repository.save(n);
    }

    public List<Notification> getUndelivered() {
        return repository.findByDeliveredFalse();
    }

    public List<Notification> getUndeliveredByChannel(String channel) {
        return repository.findByDeliveredFalseAndDeliveryChannel(channel);
    }

    // ── SEND HELPERS ──────────────────────────────────────

    public Notification sendInApp(Long userId, String message, String category) {
        Notification n = new Notification();
        n.setUserId(userId);
        n.setMessage(message);
        n.setCategory(category);
        n.setDeliveryChannel("IN_APP");
        n.setStatus("UNREAD");
        n.setDelivered(true);
        n.setDeliveredAt(LocalDateTime.now());
        n.setCreatedDate(LocalDateTime.now());
        return repository.save(n);
    }

    public Notification sendEmail(Long userId, String message, String category) {
        Notification n = new Notification();
        n.setUserId(userId);
        n.setMessage(message);
        n.setCategory(category);
        n.setDeliveryChannel("EMAIL");
        n.setStatus("UNREAD");
        n.setCreatedDate(LocalDateTime.now());
        // TODO: call EmailService
        return repository.save(n);
    }

    public Notification sendSms(Long userId, String message, String category) {
        Notification n = new Notification();
        n.setUserId(userId);
        n.setMessage(message);
        n.setCategory(category);
        n.setDeliveryChannel("SMS");
        n.setStatus("UNREAD");
        n.setCreatedDate(LocalDateTime.now());
        // TODO: call SmsService
        return repository.save(n);
    }

    public Notification sendWebhook(Long userId, String message, String category) {
        Notification n = new Notification();
        n.setUserId(userId);
        n.setMessage(message);
        n.setCategory(category);
        n.setDeliveryChannel("WEBHOOK");
        n.setStatus("UNREAD");
        n.setCreatedDate(LocalDateTime.now());
        // TODO: call WebhookService
        return repository.save(n);
    }
}