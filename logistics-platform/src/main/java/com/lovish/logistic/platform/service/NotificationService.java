
package com.lovish.logistic.platform.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.lovish.logistic.platform.dto.NotificationResponseDto;
import com.lovish.logistic.platform.entity.Notification;
import com.lovish.logistic.platform.enums.NotificationType;
import com.lovish.logistic.platform.repository.NotificationRepository;
import com.lovish.logistic.platform.repository.ShipmentRepository;
import com.lovish.logistic.platform.repository.UserRepository;

@Service
public class NotificationService {

	private final NotificationRepository notificationRepository;
	private final UserRepository userRepository;
	private final ShipmentRepository shipmentRepository;

	public NotificationService(NotificationRepository notificationRepository, UserRepository userRepository,
			ShipmentRepository shipmentRepository) {
		super();
		this.notificationRepository = notificationRepository;
		this.userRepository = userRepository;
		this.shipmentRepository = shipmentRepository;
	}

	public NotificationResponseDto createNotification(String recipientId, String title, String message,
			NotificationType type, String relatedShipmentId, String relatedTrackingNumber) {

		if (recipientId == null || recipientId.isBlank()) {
			throw new IllegalArgumentException("Notification recipient is required");
		}
	
		if (!userRepository.existsById(recipientId)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Notification recipient not found");
		}

		if (title == null || title.isBlank()) {
			throw new IllegalArgumentException("Notification title is required");
		}

		if (message == null || message.isBlank()) {
			throw new IllegalArgumentException("Notification message is required");
		}

		if (type == null) {
			throw new IllegalArgumentException("Notification type is required");
		}

		Notification notification = new Notification(recipientId, title, message, type, relatedShipmentId,
				relatedTrackingNumber);

		Notification saved = notificationRepository.save(notification);

		return toDto(saved);
	}

	public List<NotificationResponseDto> getMyNotifications(String recipientId) {

		return notificationRepository.findByRecipientIdOrderByCreatedAtDesc(recipientId).stream().map(this::toDto)
				.toList();
	}

	public List<NotificationResponseDto> getMyUnreadNotifications(String recipientId) {

		return notificationRepository.findByRecipientIdAndReadFalseOrderByCreatedAtDesc(recipientId).stream()
				.map(this::toDto).toList();
	}

	public long getUnreadCount(String recipientId) {
		return notificationRepository.countByRecipientIdAndReadFalse(recipientId);
	}

	public NotificationResponseDto markAsRead(String notificationId, String recipientId) {

		Notification notification = notificationRepository.findByIdAndRecipientId(notificationId, recipientId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Notification not found"));

		if (!notification.isRead()) {
			notification.setRead(true);
			notification.setReadAt(LocalDateTime.now());

			notification = notificationRepository.save(notification);
		}

		return toDto(notification);
	}

	public long markAllAsRead(String recipientId) {
		List<Notification> unreadNotifications = notificationRepository.findByRecipientIdAndReadFalse(recipientId);

		LocalDateTime now = LocalDateTime.now();

		for (Notification notification : unreadNotifications) {
			notification.setRead(true);
			notification.setReadAt(now);
		}

		if (!unreadNotifications.isEmpty()) {
			notificationRepository.saveAll(unreadNotifications);
		}

		return unreadNotifications.size();
	}

	private NotificationResponseDto toDto(Notification notification) {
		return new NotificationResponseDto(notification.getId(), notification.getTitle(), notification.getMessage(),
				notification.getType(), notification.getRelatedShipmentId(), notification.getRelatedTrackingNumber(),
				notification.isRead(), notification.getCreatedAt(), notification.getReadAt());
	}
}
