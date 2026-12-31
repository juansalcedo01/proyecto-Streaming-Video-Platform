package com.platform.adminroles.infrastructure.persistence.jpa;

import com.platform.adminroles.domain.model.AuditLog;
import com.platform.adminroles.domain.repository.AuditLogRepository;
import com.platform.adminroles.infrastructure.persistence.entity.AuditLogEntity;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class AuditLogRepositoryAdapter implements AuditLogRepository {
    private final SpringDataAuditLogRepository jpa;
    public AuditLogRepositoryAdapter(SpringDataAuditLogRepository jpa) { this.jpa = jpa; }

    @Override
    public AuditLog save(AuditLog d) {
        AuditLogEntity e = new AuditLogEntity();
        e.setId(d.id());
        e.setAdminUserId(d.adminUserId());
        e.setAction(d.action());
        e.setResourceType(d.resourceType());
        e.setResourceId(d.resourceId());
        e.setDetails(d.details());
        e.setCreatedAt(d.createdAt());
        jpa.save(e);
        return d;
    }

    @Override
    public List<AuditLog> findByAdminUserId(String adminUserId) {
        return jpa.findByAdminUserIdOrderByCreatedAtDesc(adminUserId).stream()
                .map(e -> new AuditLog(e.getId(), e.getAdminUserId(), e.getAction(),
                        e.getResourceType(), e.getResourceId(), e.getDetails(), e.getCreatedAt()))
                .toList();
    }
}