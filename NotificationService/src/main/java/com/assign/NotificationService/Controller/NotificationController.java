package com.assign.NotificationService.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.assign.NotificationService.Entity.Notification;
import com.assign.NotificationService.Entity.Notification.NotificationStatus;
import com.assign.NotificationService.Entity.Notification.NotificationType;
import com.assign.NotificationService.Service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

	@Autowired
	private NotificationService notificationservice;
	
	@GetMapping
	public List<Notification> getAllNotifications()
	{
		return notificationservice.getAllNotifications();
	}
	
	@PostMapping
	public Notification createNotification(@RequestBody Notification notification) {
		// TODO Auto-generated method stub
		return notificationservice.createNotification(notification);
	}

	@GetMapping("/{notificationId}")
	public Notification getNotificationById(@PathVariable Long notificationId) {
		// TODO Auto-generated method stub
		return notificationservice.getNotificationById(notificationId);
	}

	

	@GetMapping("/userId/{userId}")
	public List<Notification> getNotificationsByUserId(@PathVariable Long userId) {
		// TODO Auto-generated method stub
		return notificationservice.getNotificationsByUserId(userId);
	}

	@GetMapping("/status/{status}")
	public List<Notification> getNotificationsByStatus(@PathVariable NotificationStatus status) {
		// TODO Auto-generated method stub
		return notificationservice.getNotificationsByStatus(status);
	}

	@PutMapping("/status/{notificationId}")
	public Notification updateNotificationStatus(@PathVariable Long notificationId,@RequestParam NotificationStatus status) {
		return notificationservice.updateNotificationStatus(notificationId, status);
	}

	@DeleteMapping("/{notificationId}")
	public String deleteNotification(@PathVariable Long notificationId) {
		notificationservice.deleteNotification(notificationId);
		return "Deleted Successfully";
	}

	@GetMapping("/type/{type}")
	public List<Notification> getNotificationsByType(@PathVariable NotificationType type) {
		// TODO Auto-generated method stub
		return notificationservice.getNotificationsByType(type);
	}

}
