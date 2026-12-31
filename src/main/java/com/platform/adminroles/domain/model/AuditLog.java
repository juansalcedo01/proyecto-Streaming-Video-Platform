package com.platform.adminroles.domain.model;

import java.time.Instant;
import java.util.UUID;

public record AuditLog(
        String id,
        String adminUserId,
        String action,
        String resourceType,
        String resourceId,
        String details,
        Instant createdAt
) {
    public AuditLog {
        if (adminUserId == null || adminUserId.isBlank()) {
            throw new IllegalArgumentException("adminUserId es obligatorio para auditar");
        }
        if (action == null || action.isBlank()) {
            throw new IllegalArgumentException("La acción es obligatoria");
        }
        id = (id == null || id.isBlank()) ? UUID.randomUUID().toString() : id;
        createdAt = (createdAt == null) ? Instant.now() : createdAt;
    }
}