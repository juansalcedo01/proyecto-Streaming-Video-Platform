package com.platform.adminroles.domain.repository;

import com.platform.adminroles.domain.model.AdminUser;
import java.util.Optional;

public interface AdminUserRepository {
    AdminUser save(AdminUser adminUser);
    Optional<AdminUser> findById(String id);
    boolean existsByUsername(String username);
}