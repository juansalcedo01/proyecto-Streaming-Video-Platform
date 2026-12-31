package com.platform.mediacontent.domain.model;

public record FileStreamManifest(String manifestUrl) {
    public FileStreamManifest {
        if (manifestUrl == null || (!manifestUrl.endsWith(".m3u8") && !manifestUrl.endsWith(".mpd"))) {
            throw new IllegalArgumentException("El manifiesto debe terminar en .m3u8 (HLS) o .mpd (DASH)");
        }
    }
}