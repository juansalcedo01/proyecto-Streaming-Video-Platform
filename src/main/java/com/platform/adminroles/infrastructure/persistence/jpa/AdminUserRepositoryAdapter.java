package com.platform.adminroles.infrastructure.persistence.jpa;

import com.platform.adminroles.domain.model.*;
import com.platform.adminroles.domain.repository.AdminUserRepository;
import com.platform.adminroles.infrastructure.persistence.entity.AdminUserEntity;
import com.platform.adminroles.infrastructure.persistence.entity.RoleEntity;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
public class AdminUserRepositoryAdapter implements AdminUserRepository {
    private final SpringDataAdminUserRepository jpa;
    private final SpringDataRoleRepository roleJpa;

    public AdminUserRepositoryAdapter(SpringDataAdminUserRepository jpa, SpringDataRoleRepository roleJpa) {
        this.jpa = jpa;
        this.roleJpa = roleJpa;
    }

    @Override
    public AdminUser save(AdminUser domain) {
        AdminUserEntity e = new AdminUserEntity();
        e.setId(domain.getId());
        e.setUsername(domain.getUsername());
        e.setEmail(domain.getEmail());
        e.setActive(domain.isActive());

        Set<RoleEntity> roleEntities = domain.getRoles().stream()
                .map(r -> roleJpa.findByName(r.getName()).orElseThrow())
                .collect(Collectors.toSet());
        e.setRoles(roleEntities);
        return toDomain(jpa.save(e));
    }

    @Override
    public Optional<AdminUser> findById(String id) {
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public boolean existsByUsername(String username) {
        return jpa.existsByUsername(username);
    }

    private AdminUser toDomain(AdminUserEntity e) {
        Set<Role> roles = e.getRoles().stream()
                .map(re -> new Role(re.getId(), re.getName(), re.getDescription(),
                        re.getPermissions().stream()
                                .map(pe -> new Permission(pe.getId(), pe.getName(), pe.getDescription()))
                                .collect(Collectors.toSet())))
                .collect(Collectors.toSet());
        return new AdminUser(e.getId(), e.getUsername(), e.getEmail(), e.isActive(), roles);
    }
}