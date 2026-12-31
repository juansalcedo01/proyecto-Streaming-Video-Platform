package com.platform.adminroles.infrastructure.persistence.jpa;
import com.platform.adminroles.infrastructure.persistence.entity.AuditLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface SpringDataAuditLogRepository extends JpaRepository<AuditLogEntity, String> {
    List<AuditLogEntity> findByAdminUserIdOrderByCreatedAtDesc(String adminUserId);
}