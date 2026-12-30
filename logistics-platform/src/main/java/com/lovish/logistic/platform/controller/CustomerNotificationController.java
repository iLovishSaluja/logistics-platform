
package com.lovish.logistic.platform.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.lovish.logistic.platform.dto.NotificationResponseDto;
import com.lovish.logistic.platform.entity.User;
import com.lovish.logistic.platform.repository.UserRepository;
import com.lovish.logistic.platform.service.NotificationService;

@RestController
@RequestMapping("/api/customer/notifications")
public class CustomerNotificationController {

	private final NotificationService notificationService;
	private final UserRepository userRepository;

	public CustomerNotificationController(
	        NotificationService notificationService,
	        UserRepository userRepository) {
	    this.notificationService = notificationService;
	    this.userRepository = userRepository;
	}

	@GetMapping
	public ResponseEntity<List<NotificationResponseDto>> getNotifications(Authentication authentication) {

		String recipientId = getCurrentUserId(authentication);
		

		return ResponseEntity.ok(notificationService.getMyNotifications(recipientId));
	}

	@GetMapping("/unread")
	public ResponseEntity<List<NotificationResponseDto>> getUnreadNotifications(Authentication authentication) {

		String recipientId = getCurrentUserId(authentication);

		return ResponseEntity.ok(notificationService.getMyUnreadNotifications(recipientId));
	}

	@GetMapping("/unread-count")
	public ResponseEntity<Long> getUnreadCount(Authentication authentication) {

		String recipientId = getCurrentUserId(authentication);

		return ResponseEntity.ok(notificationService.getUnreadCount(recipientId));
	}

	@PatchMapping("/{notificationId}/read")
	public ResponseEntity<NotificationResponseDto> markAsRead(@PathVariable String notificationId,
			Authentication authentication) {

		String recipientId = getCurrentUserId(authentication);

		return ResponseEntity.ok(notificationService.markAsRead(notificationId, recipientId));
	}

	@PatchMapping("/read-all")
	public ResponseEntity<MarkAllReadResponse> markAllAsRead(Authentication authentication) {

		String recipientId = getCurrentUserId(authentication);

		long updatedCount = notificationService.markAllAsRead(recipientId);

		return ResponseEntity.ok(new MarkAllReadResponse("Notifications marked as read", updatedCount));
	}

	private String getCurrentUserId(Authentication authentication) {
	    if (authentication == null
	            || !authentication.isAuthenticated()
	            || authentication.getName() == null
	            || authentication.getName().isBlank()) {
	        throw new ResponseStatusException(
	                HttpStatus.UNAUTHORIZED,
	                "User is not authenticated");
	    }

	    String username = authentication.getName();

	    User user = userRepository.findByUsername(username)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.UNAUTHORIZED,
	                    "Authenticated user not found"));

	    return user.getId();
	}

	public static class MarkAllReadResponse {

		private String message;
		private long updatedCount;

		public MarkAllReadResponse() {
		}

		public MarkAllReadResponse(String message, long updatedCount) {
			this.message = message;
			this.updatedCount = updatedCount;
		}

		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}

		public long getUpdatedCount() {
			return updatedCount;
		}

		public void setUpdatedCount(long updatedCount) {
			this.updatedCount = updatedCount;
		}
	}
}
