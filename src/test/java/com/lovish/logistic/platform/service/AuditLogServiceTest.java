package com.lovish.logistic.platform.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import com.lovish.logistic.platform.entity.AuditLog;
import com.lovish.logistic.platform.entity.User;
import com.lovish.logistic.platform.enums.AuditAction;
import com.lovish.logistic.platform.enums.AuditEntityType;
import com.lovish.logistic.platform.enums.Role;
import com.lovish.logistic.platform.repository.AuditLogRepository;
import com.lovish.logistic.platform.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class AuditLogServiceTest {

	@Mock
	private AuditLogRepository auditLogRepository;

	@Mock
	private UserRepository userRepository;

	@InjectMocks
	private AuditLogService auditLogService;

	private User admin;

	@BeforeEach
	void setUp() {

		admin = new User();
		admin.setId("ADMIN101");
		admin.setUsername("admin01");
		admin.setRole(Role.ADMIN);
		admin.setEnabled(true);

		SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("admin01",
				"password", List.of(new SimpleGrantedAuthority("ROLE_ADMIN"))));
	}

	@AfterEach
	void tearDown() {
		SecurityContextHolder.clearContext();
	}

	@Test
	void shouldCreateAuditLogForAuthenticatedUser() {

		when(userRepository.findByUsername("admin01")).thenReturn(Optional.of(admin));

		when(auditLogRepository.save(any(AuditLog.class))).thenAnswer(invocation -> invocation.getArgument(0));

		AuditLog result = auditLogService.logActivity(AuditAction.SHIPMENT_CREATED, AuditEntityType.SHIPMENT, "SHP101",
				"Shipment created successfully");

		assertNotNull(result);
		assertEquals("ADMIN101", result.getUserId());
		assertEquals("admin01", result.getUsername());
		assertEquals(Role.ADMIN, result.getUserRole());
		assertEquals(AuditAction.SHIPMENT_CREATED, result.getAction());
		assertEquals(AuditEntityType.SHIPMENT, result.getEntityType());
		assertEquals("SHP101", result.getEntityId());
		assertEquals("Shipment created successfully", result.getDescription());
		assertNotNull(result.getTimestamp());

		verify(userRepository).findByUsername("admin01");
		verify(auditLogRepository).save(any(AuditLog.class));
	}

	@Test
	void shouldCreateAuditLogWithAdditionalDetails() {

		when(userRepository.findByUsername("admin01")).thenReturn(Optional.of(admin));

		when(auditLogRepository.save(any(AuditLog.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Map<String, Object> details = Map.of("previousStatus", "CREATED", "newStatus", "CONFIRMED");

		AuditLog result = auditLogService.logActivity(AuditAction.SHIPMENT_STATUS_CHANGED, AuditEntityType.SHIPMENT,
				"SHP102", "Shipment status changed", details);

		assertEquals(details, result.getDetails());
		assertNotNull(result.getTimestamp());
	}

	@Test
	void shouldCreateSystemGeneratedAuditLog() {

		SecurityContextHolder.clearContext();

		when(auditLogRepository.save(any(AuditLog.class))).thenAnswer(invocation -> invocation.getArgument(0));

		AuditLog result = auditLogService.logSystemActivity(AuditAction.SHIPMENT_STATUS_CHANGED,
				AuditEntityType.SHIPMENT, "SHP103", "Shipment status updated automatically");

		assertNotNull(result);
		assertNull(result.getUserId());
		assertEquals("SYSTEM", result.getUsername());
		assertNull(result.getUserRole());
		assertEquals(AuditAction.SHIPMENT_STATUS_CHANGED, result.getAction());
		assertEquals(AuditEntityType.SHIPMENT, result.getEntityType());
		assertNotNull(result.getTimestamp());

		verify(userRepository, never()).findByUsername(any());
		verify(auditLogRepository).save(any(AuditLog.class));
	}

	@Test
	void shouldThrowExceptionWhenUserIsNotAuthenticated() {

		SecurityContextHolder.clearContext();

		assertThrows(IllegalStateException.class, () -> auditLogService.logActivity(AuditAction.SHIPMENT_CREATED,
				AuditEntityType.SHIPMENT, "SHP104", "Shipment created"));

		verify(auditLogRepository, never()).save(any(AuditLog.class));
	}

	@Test
	void shouldThrowExceptionWhenAuthenticatedUserDoesNotExist() {

		when(userRepository.findByUsername("admin01")).thenReturn(Optional.empty());

		assertThrows(IllegalStateException.class, () -> auditLogService.logActivity(AuditAction.SHIPMENT_CREATED,
				AuditEntityType.SHIPMENT, "SHP105", "Shipment created"));

		verify(auditLogRepository, never()).save(any(AuditLog.class));
	}

	@Test
	void shouldRejectEmptyDescription() {

		assertThrows(IllegalArgumentException.class, () -> auditLogService.logActivity(AuditAction.SHIPMENT_CREATED,
				AuditEntityType.SHIPMENT, "SHP106", " "));

		verify(userRepository, never()).findByUsername(any());
		verify(auditLogRepository, never()).save(any(AuditLog.class));
	}

	@Test
	void shouldRejectNullAction() {

		assertThrows(IllegalArgumentException.class,
				() -> auditLogService.logActivity(null, AuditEntityType.SHIPMENT, "SHP107", "Test activity"));

		verify(auditLogRepository, never()).save(any(AuditLog.class));
	}

	@Test
	void shouldRejectNullEntityType() {

		assertThrows(IllegalArgumentException.class,
				() -> auditLogService.logActivity(AuditAction.SHIPMENT_CREATED, null, "SHP108", "Test activity"));

		verify(auditLogRepository, never()).save(any(AuditLog.class));
	}
}
