
package com.lovish.logistic.platform.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.lovish.logistic.platform.entity.AuditLog;
import com.lovish.logistic.platform.enums.AuditAction;
import com.lovish.logistic.platform.enums.AuditEntityType;
import com.lovish.logistic.platform.enums.Role;

@Repository
public interface AuditLogRepository extends MongoRepository<AuditLog, String> {

	// Retrieve all audit logs, newest first
	List<AuditLog> findAllByOrderByTimestampDesc();

	// Retrieve audit logs by user ID
	List<AuditLog> findByUserIdOrderByTimestampDesc(String userId);

	// Retrieve audit logs by action
	List<AuditLog> findByActionOrderByTimestampDesc(AuditAction action);

	// Retrieve audit logs by entity type
	List<AuditLog> findByEntityTypeOrderByTimestampDesc(AuditEntityType entityType);

	// Retrieve audit logs by entity ID
	List<AuditLog> findByEntityIdOrderByTimestampDesc(String entityId);

	// Retrieve activity history of a particular entity
	List<AuditLog> findByEntityTypeAndEntityIdOrderByTimestampDesc(AuditEntityType entityType, String entityId);

	// Retrieve audit logs by user role
	List<AuditLog> findByUserRoleOrderByTimestampDesc(Role userRole);
}
