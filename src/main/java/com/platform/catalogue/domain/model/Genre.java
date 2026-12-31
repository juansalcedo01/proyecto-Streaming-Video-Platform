package com.platform.catalogue.domain.model;

public record Genre(String name) {
    public Genre {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El género no puede estar vacío");
        }
        name = name.trim().toUpperCase();
    }
}