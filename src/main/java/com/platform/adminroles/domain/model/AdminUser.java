package com.platform.adminroles.domain.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class AdminUser {
    private final String id;
    private final String username;
    private final String email;
    private boolean active;
    private final Set<Role> roles;

    public AdminUser(String id, String username, String email, boolean active, Set<Role> roles) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("El username es obligatorio");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("El email es inválido");
        }
        this.id = (id == null || id.isBlank()) ? UUID.randomUUID().toString() : id;
        this.username = username.trim();
        this.email = email.trim().toLowerCase();
        this.active = active;
        this.roles = new HashSet<>(roles != null ? roles : Set.of());
    }

    public boolean hasPermission(String permissionName) {
        if (!active) return false;
        return roles.stream().anyMatch(role -> role.hasPermission(permissionName));
    }

    public void assignRole(Role role) {
        this.roles.add(role);
    }

    public void deactivate() {
        this.active = false;
    }

    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public boolean isActive() { return active; }
    public Set<Role> getRoles() { return Collections.unmodifiableSet(roles); }
}