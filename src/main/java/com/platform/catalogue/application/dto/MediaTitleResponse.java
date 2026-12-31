package com.platform.catalogue.application.dto;

import java.util.Set;

public record MediaTitleResponse(
        String id,
        String title,
        String synopsis,
        int releaseYear,
        String mediaType,
        String status,
        String mediaAssetId,
        Set<String> genres,
        String castMembers
) {}