package com.platform.adminroles.infrastructure.persistence.jpa;

import com.platform.adminroles.domain.model.Permission;
import com.platform.adminroles.domain.model.Role;
import com.platform.adminroles.domain.repository.RoleRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class RoleRepositoryAdapter implements RoleRepository {
    private final SpringDataRoleRepository jpa;
    public RoleRepositoryAdapter(SpringDataRoleRepository jpa) { this.jpa = jpa; }

    @Override
    public Optional<Role> findByName(String name) {
        return jpa.findByName(name).map(re -> new Role(
                re.getId(), re.getName(), re.getDescription(),
                re.getPermissions().stream()
                        .map(pe -> new Permission(pe.getId(), pe.getName(), pe.getDescription()))
                        .collect(Collectors.toSet())
        ));
    }
}