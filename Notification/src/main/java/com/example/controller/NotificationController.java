package com.example.controller;

import com.example.dto.NotificationDTO;
import com.example.dto.NotificationRequestDTO;
import com.example.dto.NotificationResponseDTO;
import com.example.entity.Notification;
import com.example.service.NotificationService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/notification/api")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    // ── CRUD ──────────────────────────────────────────────

    // Called by Feign from Integration service
    @PostMapping("/addNotification")
    public ResponseEntity<NotificationResponseDTO> addNotification(
            @RequestBody NotificationRequestDTO dto) {
        Notification notification = new Notification();
        notification.setUserId(dto.getUserId());
        notification.setMessage(dto.getMessage());
        notification.setCategory(dto.getCategory());
        notification.setStatus(dto.getStatus());
        notification.setReadFlag(dto.isReadFlag());
        notification.setCreatedDate(dto.getCreatedDate());
        notification.setDeliveryChannel(
            dto.getDeliveryChannel() != null ? dto.getDeliveryChannel() : "IN_APP"
        );

        Notification saved = service.save(notification);

        NotificationResponseDTO response = new NotificationResponseDTO();
        response.setNotification(saved);
        response.setMessage("Notification added successfully");
        response.setStatusCode(201);
        return ResponseEntity.status(201).body(response);
    }

    @PostMapping("/updateNotification")
    public ResponseEntity<NotificationResponseDTO> updateNotification(
            @RequestBody NotificationDTO dto) {
        Notification updated = service.update(dto.getNotification());
        NotificationResponseDTO response = new NotificationResponseDTO();
        response.setNotification(updated);
        response.setMessage("Notification updated successfully");
        response.setStatusCode(200);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/findNotification/{id}")
    public ResponseEntity<Notification> findNotification(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/fetchAllNotifications")
    public ResponseEntity<List<Notification>> fetchAllNotifications() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/fetchNotificationsWithPagination")
    public ResponseEntity<Page<Notification>> fetchNotificationsWithPagination(
            @RequestParam int page,
            @RequestParam int size) {
        return ResponseEntity.ok(service.getAllWithPagination(page, size));
    }

    @DeleteMapping("/deleteNotification/{id}")
    public ResponseEntity<NotificationResponseDTO> deleteNotification(@PathVariable Long id) {
        Notification deleted = service.delete(id);
        NotificationResponseDTO response = new NotificationResponseDTO();
        response.setNotification(deleted);
        response.setMessage("Notification deleted successfully");
        response.setStatusCode(200);
        return ResponseEntity.ok(response);
    }

    // ── READ / UNREAD ──────────────────────────────────────

    @GetMapping("/fetchUnreadNotifications/{userId}")
    public ResponseEntity<List<Notification>> getUnreadAlerts(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getUnreadAlerts(userId));
    }

    @PutMapping("/markAsRead/{id}")
    public ResponseEntity<Notification> markAsRead(@PathVariable Long id) {
        return ResponseEntity.ok(service.markAsRead(id));
    }

    @GetMapping("/countUnread/{userId}")
    public ResponseEntity<Long> countUnread(@PathVariable Long userId) {
        return ResponseEntity.ok(service.countUnread(userId));
    }

    // ── FILTER BY CATEGORY ────────────────────────────────

    @GetMapping("/fetchNotificationsByCategory/{category}")
    public ResponseEntity<List<Notification>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(service.getByCategory(category));
    }

    @GetMapping("/fetchNotificationsByUserAndCategory/{userId}/{category}")
    public ResponseEntity<List<Notification>> getByUserAndCategory(
            @PathVariable Long userId,
            @PathVariable String category) {
        return ResponseEntity.ok(service.getByUserAndCategory(userId, category));
    }

    // ── FILTER BY STATUS ──────────────────────────────────

    @GetMapping("/fetchNotificationsByStatus/{status}")
    public ResponseEntity<List<Notification>> getByStatus(@PathVariable String status) {
        return ResponseEntity.ok(service.getByStatus(status));
    }

    @GetMapping("/fetchNotificationsByUserAndStatus/{userId}/{status}")
    public ResponseEntity<List<Notification>> getByUserAndStatus(
            @PathVariable Long userId,
            @PathVariable String status) {
        return ResponseEntity.ok(service.getByUserAndStatus(userId, status));
    }

    // ── FILTER BY USER ────────────────────────────────────

    @GetMapping("/fetchNotificationsByUser/{userId}")
    public ResponseEntity<List<Notification>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getByUser(userId));
    }

    @GetMapping("/fetchNotificationsByUser/{userId}/paginated")
    public ResponseEntity<Page<Notification>> getByUserPaginated(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.getByUserWithPagination(userId, page, size));
    }

    // ── DELIVERY ──────────────────────────────────────────

    @PutMapping("/markAsDelivered/{id}")
    public ResponseEntity<Notification> markAsDelivered(@PathVariable Long id) {
        return ResponseEntity.ok(service.markAsDelivered(id));
    }

    @GetMapping("/fetchUndeliveredNotifications")
    public ResponseEntity<List<Notification>> getUndelivered() {
        return ResponseEntity.ok(service.getUndelivered());
    }

    @GetMapping("/fetchUndeliveredByChannel/{channel}")
    public ResponseEntity<List<Notification>> getUndeliveredByChannel(@PathVariable String channel) {
        return ResponseEntity.ok(service.getUndeliveredByChannel(channel));
    }

    // ── SEND ──────────────────────────────────────────────

    @PostMapping("/sendInApp/{userId}")
    public ResponseEntity<Notification> sendInApp(
            @PathVariable Long userId,
            @RequestParam String message,
            @RequestParam String category) {
        return ResponseEntity.ok(service.sendInApp(userId, message, category));
    }

    @PostMapping("/sendEmail/{userId}")
    public ResponseEntity<Notification> sendEmail(
            @PathVariable Long userId,
            @RequestParam String message,
            @RequestParam String category) {
        return ResponseEntity.ok(service.sendEmail(userId, message, category));
    }

    @PostMapping("/sendSms/{userId}")
    public ResponseEntity<Notification> sendSms(
            @PathVariable Long userId,
            @RequestParam String message,
            @RequestParam String category) {
        return ResponseEntity.ok(service.sendSms(userId, message, category));
    }

    @PostMapping("/sendWebhook/{userId}")
    public ResponseEntity<Notification> sendWebhook(
            @PathVariable Long userId,
            @RequestParam String message,
            @RequestParam String category) {
        return ResponseEntity.ok(service.sendWebhook(userId, message, category));
    }
}