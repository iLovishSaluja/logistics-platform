
package com.lovish.logistic.platform.service;

import org.springframework.stereotype.Service;

import com.lovish.logistic.platform.enums.NotificationType;

@Service
public class ShipmentNotificationService {

	private final NotificationService notificationService;

	public ShipmentNotificationService(NotificationService notificationService) {
		this.notificationService = notificationService;
	}

	public void shipmentCreated(String customerId, String shipmentId, String trackingNumber) {

		notificationService.createNotification(customerId, "Shipment created",
				"Your shipment has been created successfully." + trackingSuffix(trackingNumber),
				NotificationType.SHIPMENT_CREATED, shipmentId, trackingNumber);
	}

	public void shipmentStatusUpdated(String customerId, String shipmentId, String trackingNumber, String newStatus) {

		notificationService.createNotification(customerId, "Shipment status updated",
				"Your shipment status is now " + newStatus + "." + trackingSuffix(trackingNumber),
				NotificationType.SHIPMENT_STATUS_UPDATED, shipmentId, trackingNumber);
	}

	public void deliveryAssigned(String customerId, String shipmentId, String trackingNumber) {

		notificationService.createNotification(customerId, "Delivery agent assigned",
				"A delivery agent has been assigned to your shipment." + trackingSuffix(trackingNumber),
				NotificationType.DELIVERY_ASSIGNED, shipmentId, trackingNumber);
	}

	public void deliveryReassigned(String customerId, String shipmentId, String trackingNumber) {

		notificationService.createNotification(customerId, "Delivery agent reassigned",
				"The delivery agent for your shipment has been updated." + trackingSuffix(trackingNumber),
				NotificationType.DELIVERY_REASSIGNED, shipmentId, trackingNumber);
	}

	public void deliveryFailed(String customerId, String shipmentId, String trackingNumber, String reason) {

		String message = "A delivery attempt was unsuccessful." + trackingSuffix(trackingNumber);

		if (reason != null && !reason.isBlank()) {
			message += " Reason: " + reason;
		}

		notificationService.createNotification(customerId, "Delivery attempt failed", message,
				NotificationType.DELIVERY_FAILED, shipmentId, trackingNumber);
	}

	public void deliveryOtpRequired(String customerId, String shipmentId, String trackingNumber, String otp) {
		notificationService.createNotification(customerId, "Delivery OTP: " + otp,
				"Share this OTP with the receiver only. Valid for 10 minutes." + trackingSuffix(trackingNumber),
				NotificationType.DELIVERY_OTP_REQUIRED, shipmentId, trackingNumber);
	}

	private String trackingSuffix(String trackingNumber) {
		if (trackingNumber == null || trackingNumber.isBlank()) {
			return "";
		}

		return " Tracking number: " + trackingNumber + ".";
	}
}
