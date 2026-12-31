package com.assign.NotificationService.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.assign.NotificationService.Entity.Notification;
import com.assign.NotificationService.Entity.Notification.NotificationStatus;
import com.assign.NotificationService.Entity.Notification.NotificationType;
import com.assign.NotificationService.Repository.NotificationRepository;

@Service
public class NotificationServiceImple implements NotificationService {

	@Autowired
	private NotificationRepository notificationrepo;
	@Override
	public Notification createNotification(Notification notification) {
		// TODO Auto-generated method stub
		return notificationrepo.save(notification);
	}

	@Override
	public Notification getNotificationById(Long notificationId) {
		// TODO Auto-generated method stub
		return notificationrepo.findByNotificationId(notificationId);
	}

	@Override
	public List<Notification> getAllNotifications() {
		// TODO Auto-generated method stub
		return notificationrepo.findAll();
	}

	@Override
	public List<Notification> getNotificationsByUserId(Long userId) {
		// TODO Auto-generated method stub
		return notificationrepo.findNotificationByUserId(userId);
	}

	@Override
	public List<Notification> getNotificationsByStatus(NotificationStatus status) {
		// TODO Auto-generated method stub
		return notificationrepo.findNotificationByNotificationStatus(status);
	}

	@Override
	@Transactional
	public Notification updateNotificationStatus(Long notificationId, NotificationStatus status) {
		Notification n = notificationrepo.findByNotificationId(notificationId);
		if(n == null)
		{
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Notification not found");
		}
		n.setNotificationStatus(status);
		notificationrepo.save(n);
		return n;
	}

	@Override
	@Transactional
	public void deleteNotification(Long notificationId) {
		Notification n = notificationrepo.findByNotificationId(notificationId);
		if(n == null)
		{
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Notification not found");
		}
		notificationrepo.deleteByNotificationId(notificationId);
	}

	@Override
	public List<Notification> getNotificationsByType(NotificationType type) {
		// TODO Auto-generated method stub
		return notificationrepo.findNotificationByNotificationType(type);
	}

}
