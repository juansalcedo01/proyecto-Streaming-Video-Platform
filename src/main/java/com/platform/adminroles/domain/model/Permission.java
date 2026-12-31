package com.platform.adminroles.domain.model;

public record Permission(String id, String name, String description) {
    public Permission {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre del permiso es obligatorio");
        }
        name = name.trim().toUpperCase();
    }
}