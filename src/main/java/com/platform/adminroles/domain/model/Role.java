package com.platform.adminroles.domain.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class Role {
    private final String id;
    private final String name;
    private final String description;
    private final Set<Permission> permissions;

    public Role(String id, String name, String description, Set<Permission> permissions) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre del rol es obligatorio");
        }
        this.id = (id == null || id.isBlank()) ? UUID.randomUUID().toString() : id;
        this.name = name.trim().toUpperCase();
        this.description = description;
        this.permissions = new HashSet<>(permissions != null ? permissions : Set.of());
    }

    public boolean hasPermission(String permissionName) {
        return permissions.stream().anyMatch(p -> p.name().equalsIgnoreCase(permissionName));
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Set<Permission> getPermissions() { return Collections.unmodifiableSet(permissions); }
}