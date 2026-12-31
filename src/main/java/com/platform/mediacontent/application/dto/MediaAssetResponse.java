package com.platform.mediacontent.application.dto;

import java.util.List;

public record MediaAssetResponse(
        String id,
        String originalFileName,
        String storagePath,
        String codec,
        int durationSeconds,
        String status,
        String manifestUrl,
        List<ProfileDto> profiles
) {
    public record ProfileDto(String id, String resolution, int bitrateKbps, String videoCodec, String filePath) {}
}