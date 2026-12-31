package com.platform.mediacontent.domain.model;

import java.util.Set;
import java.util.UUID;

public record EncodingProfile(
        String id,
        String resolution,
        int bitrateKbps,
        String videoCodec,
        String filePath
) {
    private static final Set<String> ALLOWED_RESOLUTIONS = Set.of("480p", "720p", "1080p", "4K");
    private static final Set<String> ALLOWED_CODECS = Set.of("H264", "H265", "AV1", "VP9");

    public EncodingProfile {
        if (resolution == null || !ALLOWED_RESOLUTIONS.contains(resolution)) {
            throw new IllegalArgumentException("Resolución inválida. Permitidas: " + ALLOWED_RESOLUTIONS);
        }
        if (bitrateKbps < 300 || bitrateKbps > 50000) {
            throw new IllegalArgumentException("Bitrate inválido: debe estar entre 300 y 50000 kbps");
        }
        if (videoCodec == null || !ALLOWED_CODECS.contains(videoCodec.trim().toUpperCase())) {
            throw new IllegalArgumentException("Códec inválido. Permitidos: " + ALLOWED_CODECS);
        }
        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("La ruta del archivo codificado es obligatoria");
        }
        id = (id == null || id.isBlank()) ? UUID.randomUUID().toString() : id;
        videoCodec = videoCodec.trim().toUpperCase();
    }
}