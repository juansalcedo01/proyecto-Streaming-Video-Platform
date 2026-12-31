package com.platform.adminroles.infrastructure.persistence.jpa;
import com.platform.adminroles.infrastructure.persistence.entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface SpringDataPermissionRepository extends JpaRepository<PermissionEntity, String> {}