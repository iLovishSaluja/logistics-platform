
package com.lovish.logistic.platform.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.lovish.logistic.platform.entity.Notification;

public interface NotificationRepository extends MongoRepository<Notification, String> {

	List<Notification> findByRecipientIdOrderByCreatedAtDesc(String recipientId);

	List<Notification> findByRecipientIdAndReadFalseOrderByCreatedAtDesc(String recipientId);

	long countByRecipientIdAndReadFalse(String recipientId);

	Optional<Notification> findByIdAndRecipientId(String id, String recipientId);

	List<Notification> findByRecipientIdAndReadFalse(String recipientId);
}
