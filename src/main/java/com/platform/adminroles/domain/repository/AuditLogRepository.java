package com.platform.adminroles.domain.repository;

import com.platform.adminroles.domain.model.AuditLog;
import java.util.List;

public interface AuditLogRepository {
    AuditLog save(AuditLog auditLog);
    List<AuditLog> findByAdminUserId(String adminUserId);
}