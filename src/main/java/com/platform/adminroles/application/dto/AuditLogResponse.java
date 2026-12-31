package com.platform.adminroles.application.dto;

import java.time.Instant;

public record AuditLogResponse(
        String id,
        String adminUserId,
        String action,
        String resourceType,
        String resourceId,
        String details,
        Instant createdAt
) {}