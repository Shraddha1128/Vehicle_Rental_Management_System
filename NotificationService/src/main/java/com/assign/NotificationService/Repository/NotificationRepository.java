package com.assign.NotificationService.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.assign.NotificationService.Entity.Notification;
import com.assign.NotificationService.Entity.Notification.NotificationStatus;
import com.assign.NotificationService.Entity.Notification.NotificationType;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Integer> {

	Notification findByNotificationId(Long notificationId);

	List<Notification> findNotificationByUserId(Long userId);

	List<Notification> findNotificationByNotificationStatus(NotificationStatus status);

	List<Notification> findNotificationByNotificationType(NotificationType type);

	void deleteByNotificationId(Long notificationId);

}
