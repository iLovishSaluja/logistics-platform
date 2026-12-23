package com.lovish.logistic.platform.dto;
import java.time.LocalDateTime;

import com.lovish.logistic.platform.enums.NotificationType;

public class NotificationResponseDto {

	private String id;
	private String title;
	private String message;
	private NotificationType type;
	private String relatedShipmentId;
	private String relatedTrackingNumber;
	private boolean read;
	private LocalDateTime createdAt;
	private LocalDateTime readAt;

	public NotificationResponseDto() {
	}

	public NotificationResponseDto(String id, String title, String message, NotificationType type,
			String relatedShipmentId, String relatedTrackingNumber, boolean read, LocalDateTime createdAt,
			LocalDateTime readAt) {

		this.id = id;
		this.title = title;
		this.message = message;
		this.type = type;
		this.relatedShipmentId = relatedShipmentId;
		this.relatedTrackingNumber = relatedTrackingNumber;
		this.read = read;
		this.createdAt = createdAt;
		this.readAt = readAt;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public NotificationType getType() {
		return type;
	}

	public void setType(NotificationType type) {
		this.type = type;
	}

	public String getRelatedShipmentId() {
		return relatedShipmentId;
	}

	public void setRelatedShipmentId(String relatedShipmentId) {
		this.relatedShipmentId = relatedShipmentId;
	}

	public String getRelatedTrackingNumber() {
		return relatedTrackingNumber;
	}

	public void setRelatedTrackingNumber(String relatedTrackingNumber) {
		this.relatedTrackingNumber = relatedTrackingNumber;
	}

	public boolean isRead() {
		return read;
	}

	public void setRead(boolean read) {
		this.read = read;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getReadAt() {
		return readAt;
	}

	public void setReadAt(LocalDateTime readAt) {
		this.readAt = readAt;
	}
}
