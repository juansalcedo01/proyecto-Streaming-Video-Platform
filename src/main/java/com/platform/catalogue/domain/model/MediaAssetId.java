package com.platform.catalogue.domain.model;

public record MediaAssetId(String value) {
    public MediaAssetId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El MediaAssetId es obligatorio");
        }
    }
}