
package com.lovish.logistic.platform.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;

import com.lovish.logistic.platform.entity.AuditLog;
import com.lovish.logistic.platform.enums.AuditAction;
import com.lovish.logistic.platform.enums.AuditEntityType;
import com.lovish.logistic.platform.enums.Role;

@DataMongoTest
class AuditLogRepositoryTest {

    @Autowired
    private AuditLogRepository auditLogRepository;

    private final List<String> createdIds = new ArrayList<>();

    private String testUserId;
    private String testEntityId;

    @BeforeEach
    void setUp() {
        String uniqueId = UUID.randomUUID().toString();

        testUserId = "test-user-" + uniqueId;
        testEntityId = "test-shipment-" + uniqueId;
    }

    @AfterEach
    void cleanUp() {
        // Delete only records created by this test.
        for (String id : createdIds) {
            auditLogRepository.deleteById(id);
        }

        createdIds.clear();
    }

    private AuditLog saveTestLog(
            String userId,
            AuditAction action,
            AuditEntityType entityType,
            String entityId,
            LocalDateTime timestamp) {

        AuditLog auditLog = new AuditLog(
                userId,
                "testuser",
                Role.ADMIN,
                action,
                entityType,
                entityId,
                "Test audit activity",
                timestamp,
                Map.of("source", "repository-test")
        );

        AuditLog saved = auditLogRepository.save(auditLog);

        createdIds.add(saved.getId());

        return saved;
    }

    @Test
    void shouldSaveAndFindAuditLogById() {

        AuditLog saved = saveTestLog(
                testUserId,
                AuditAction.SHIPMENT_CREATED,
                AuditEntityType.SHIPMENT,
                testEntityId,
                LocalDateTime.now()
        );

        assertNotNull(saved.getId());

        var result = auditLogRepository.findById(saved.getId());

        assertTrue(result.isPresent());
        assertEquals(testUserId, result.get().getUserId());
        assertEquals(AuditAction.SHIPMENT_CREATED,
                result.get().getAction());
    }

    @Test
    void shouldFindLogsByUserId() {

        saveTestLog(
                testUserId,
                AuditAction.SHIPMENT_CREATED,
                AuditEntityType.SHIPMENT,
                testEntityId,
                LocalDateTime.now()
        );

        List<AuditLog> results =
                auditLogRepository.findByUserIdOrderByTimestampDesc(
                        testUserId
                );

        assertFalse(results.isEmpty());
        assertTrue(results.stream()
                .allMatch(log -> testUserId.equals(log.getUserId())));
    }

    @Test
    void shouldFindLogsByAction() {

        saveTestLog(
                testUserId,
                AuditAction.SHIPMENT_CREATED,
                AuditEntityType.SHIPMENT,
                testEntityId,
                LocalDateTime.now()
        );

        List<AuditLog> results =
                auditLogRepository.findByActionOrderByTimestampDesc(
                        AuditAction.SHIPMENT_CREATED
                );

        assertTrue(results.stream().anyMatch(
                log -> testUserId.equals(log.getUserId())
        ));
    }

    @Test
    void shouldFindLogsByEntityType() {

        saveTestLog(
                testUserId,
                AuditAction.SHIPMENT_CREATED,
                AuditEntityType.SHIPMENT,
                testEntityId,
                LocalDateTime.now()
        );

        List<AuditLog> results =
                auditLogRepository.findByEntityTypeOrderByTimestampDesc(
                        AuditEntityType.SHIPMENT
                );

        assertTrue(results.stream().anyMatch(
                log -> testEntityId.equals(log.getEntityId())
        ));
    }

    @Test
    void shouldFindLogsByEntityId() {

        saveTestLog(
                testUserId,
                AuditAction.SHIPMENT_CREATED,
                AuditEntityType.SHIPMENT,
                testEntityId,
                LocalDateTime.now()
        );

        List<AuditLog> results =
                auditLogRepository.findByEntityIdOrderByTimestampDesc(
                        testEntityId
                );

        assertFalse(results.isEmpty());
        assertTrue(results.stream()
                .allMatch(log -> testEntityId.equals(log.getEntityId())));
    }

    @Test
    void shouldFindLogsByEntityTypeAndEntityId() {

        saveTestLog(
                testUserId,
                AuditAction.SHIPMENT_CREATED,
                AuditEntityType.SHIPMENT,
                testEntityId,
                LocalDateTime.now()
        );

        List<AuditLog> results =
                auditLogRepository
                        .findByEntityTypeAndEntityIdOrderByTimestampDesc(
                                AuditEntityType.SHIPMENT,
                                testEntityId
                        );

        assertFalse(results.isEmpty());
        assertEquals(testEntityId, results.get(0).getEntityId());
        assertEquals(AuditEntityType.SHIPMENT,
                results.get(0).getEntityType());
    }

    @Test
    void shouldFindLogsByUserRole() {

        saveTestLog(
                testUserId,
                AuditAction.SHIPMENT_CREATED,
                AuditEntityType.SHIPMENT,
                testEntityId,
                LocalDateTime.now()
        );

        List<AuditLog> results =
                auditLogRepository.findByUserRoleOrderByTimestampDesc(
                        Role.ADMIN
                );

        assertTrue(results.stream().anyMatch(
                log -> testUserId.equals(log.getUserId())
        ));
    }

    @Test
    void shouldReturnLogsInDescendingTimestampOrder() {

        LocalDateTime olderTime = LocalDateTime.now().minusHours(2);
        LocalDateTime newerTime = LocalDateTime.now().minusHours(1);

        saveTestLog(
                testUserId,
                AuditAction.SHIPMENT_CREATED,
                AuditEntityType.SHIPMENT,
                testEntityId,
                olderTime
        );

        saveTestLog(
                testUserId,
                AuditAction.SHIPMENT_UPDATED,
                AuditEntityType.SHIPMENT,
                testEntityId,
                newerTime
        );

        List<AuditLog> results =
                auditLogRepository.findByUserIdOrderByTimestampDesc(
                        testUserId
                );

        assertEquals(2, results.size());
        assertTrue(
                results.get(0).getTimestamp()
                        .isAfter(results.get(1).getTimestamp())
        );
    }
}
