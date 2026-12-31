package com.platform.mediacontent.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class MediaAsset {
    private final String id;
    private final String originalFileName;
    private final String storagePath;
    private final String codec;
    private final int durationSeconds;
    private AssetStatus status;
    private FileStreamManifest manifest;
    private final List<EncodingProfile> profiles;

    public MediaAsset(String id, String originalFileName, String storagePath,
                      String codec, int durationSeconds, AssetStatus status,
                      FileStreamManifest manifest, List<EncodingProfile> profiles) {
        if (originalFileName == null || !originalFileName.toLowerCase().endsWith(".mp4")) {
            throw new IllegalArgumentException("El archivo fuente debe ser formato .mp4");
        }
        if (storagePath == null || storagePath.isBlank()) {
            throw new IllegalArgumentException("La ruta de almacenamiento es obligatoria");
        }
        if (durationSeconds <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor a 0 segundos");
        }
        this.id = (id == null || id.isBlank()) ? UUID.randomUUID().toString() : id;
        this.originalFileName = originalFileName.trim();
        this.storagePath = storagePath.trim();
        this.codec = (codec == null || codec.isBlank()) ? "H264" : codec.trim().toUpperCase();
        this.durationSeconds = durationSeconds;
        this.status = (status == null) ? AssetStatus.UPLOADED : status;
        this.manifest = manifest;
        this.profiles = new ArrayList<>(profiles != null ? profiles : List.of());
    }

    public void addEncodingProfile(EncodingProfile profile) {
        boolean existsResolution = this.profiles.stream()
                .anyMatch(p -> p.resolution().equals(profile.resolution()));
        if (existsResolution) {
            throw new IllegalStateException("Ya existe un perfil codificado para la resolución " + profile.resolution());
        }
        this.profiles.add(profile);
        this.status = AssetStatus.ENCODING;
    }

    public void markAsReady(String manifestUrl) {
        if (this.profiles.isEmpty()) {
            throw new IllegalStateException("No se puede marcar como READY sin al menos un EncodingProfile");
        }
        this.manifest = new FileStreamManifest(manifestUrl);
        this.status = AssetStatus.READY;
    }

    public String getId() { return id; }
    public String getOriginalFileName() { return originalFileName; }
    public String getStoragePath() { return storagePath; }
    public String getCodec() { return codec; }
    public int getDurationSeconds() { return durationSeconds; }
    public AssetStatus getStatus() { return status; }
    public FileStreamManifest getManifest() { return manifest; }
    public List<EncodingProfile> getProfiles() { return Collections.unmodifiableList(profiles); }
}