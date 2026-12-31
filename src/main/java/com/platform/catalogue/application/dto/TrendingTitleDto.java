package com.platform.catalogue.application.dto;

public record TrendingTitleDto(
        String id,
        String title,
        int releaseYear,
        String mediaType
) {}