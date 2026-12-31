package com.platform.adminroles.infrastructure.persistence.jpa;
import com.platform.adminroles.infrastructure.persistence.entity.AdminUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface SpringDataAdminUserRepository extends JpaRepository<AdminUserEntity, String> {
    boolean existsByUsername(String username);
}