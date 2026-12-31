package com.platform.adminroles.domain.repository;

import com.platform.adminroles.domain.model.Role;
import java.util.Optional;

public interface RoleRepository {
    Optional<Role> findByName(String name);
}