package com.assign.NotificationService.Entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;




@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId;

    private Long userId;

    private String recipientEmail;

    private String subject;

    private String message;

    @Enumerated(EnumType.STRING)
    private NotificationType notificationType;

    @Enumerated(EnumType.STRING)
    private NotificationStatus notificationStatus;

    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum NotificationType {
        BOOKING_CONFIRMATION,
        PAYMENT_SUCCESS,
        PAYMENT_FAILED,
        RENTAL_STARTED,
        RENTAL_COMPLETED,
        BOOKING_CANCELLED
    }

    public enum NotificationStatus {
        PENDING,
        SENT,
        FAILED
    }
}