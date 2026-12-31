package com.assign.NotificationService.Service;

import java.util.List;

import com.assign.NotificationService.Entity.Notification;
import com.assign.NotificationService.Entity.Notification.NotificationStatus;

public interface NotificationService {

	Notification createNotification(Notification notification);

    Notification getNotificationById(Long notificationId);

    List<Notification> getAllNotifications();

    List<Notification> getNotificationsByUserId(Long userId);

    List<Notification> getNotificationsByStatus(NotificationStatus status);

    Notification updateNotificationStatus(Long notificationId, NotificationStatus status);

    void deleteNotification(Long notificationId);

    //Notification sendNotification(Long notificationId);

    List<Notification> getNotificationsByType(Notification.NotificationType type);
}
