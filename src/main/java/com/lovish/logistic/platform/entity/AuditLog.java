
package com.lovish.logistic.platform.entity;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import com.lovish.logistic.platform.enums.AuditAction;
import com.lovish.logistic.platform.enums.AuditEntityType;
import com.lovish.logistic.platform.enums.Role;

@Document(collection = "audit_logs")
@CompoundIndexes({ @CompoundIndex(name = "audit_user_timestamp_idx", def = "{'userId': 1, 'timestamp': -1}"),
		@CompoundIndex(name = "audit_entity_timestamp_idx", def = "{'entityType': 1, 'entityId': 1, 'timestamp': -1}") })
public class AuditLog {

	@Id
	private String id;

	@Indexed
	private String userId;

	private String username;

	@Indexed
	private Role userRole;

	@Indexed
	private AuditAction action;

	@Indexed
	private AuditEntityType entityType;

	@Indexed
	private String entityId;

	private String description;

	@Indexed
	private LocalDateTime timestamp;

	private Map<String, Object> details;

	public AuditLog() {
		super();
	}

	public AuditLog(String userId, String username, Role userRole, AuditAction action, AuditEntityType entityType,
			String entityId, String description, LocalDateTime timestamp, Map<String, Object> details) {

		this.userId = userId;
		this.username = username;
		this.userRole = userRole;
		this.action = action;
		this.entityType = entityType;
		this.entityId = entityId;
		this.description = description;
		this.timestamp = timestamp;
		this.details = details;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Role getUserRole() {
		return userRole;
	}

	public void setUserRole(Role userRole) {
		this.userRole = userRole;
	}

	public AuditAction getAction() {
		return action;
	}

	public void setAction(AuditAction action) {
		this.action = action;
	}

	public AuditEntityType getEntityType() {
		return entityType;
	}

	public void setEntityType(AuditEntityType entityType) {
		this.entityType = entityType;
	}

	public String getEntityId() {
		return entityId;
	}

	public void setEntityId(String entityId) {
		this.entityId = entityId;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public Map<String, Object> getDetails() {
		return details;
	}

	public void setDetails(Map<String, Object> details) {
		this.details = details;
	}
}
