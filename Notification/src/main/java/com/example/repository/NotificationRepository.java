package com.example.repository;

import com.example.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    // Unread by userId
    List<Notification> findByUserIdAndReadFlagFalse(Long userId);

    // All by userId
    List<Notification> findByUserId(Long userId);

    // By category
    List<Notification> findByCategory(String category);

    // By status
    List<Notification> findByStatus(String status);

    // By userId and category
    List<Notification> findByUserIdAndCategory(Long userId, String category);

    // By userId and status
    List<Notification> findByUserIdAndStatus(Long userId, String status);

    // Undelivered
    List<Notification> findByDeliveredFalse();

    // Undelivered by channel
    List<Notification> findByDeliveredFalseAndDeliveryChannel(String deliveryChannel);

    // Paginated by userId
    Page<Notification> findByUserId(Long userId, Pageable pageable);

    // Count unread by userId
    long countByUserIdAndReadFlagFalse(Long userId);
}