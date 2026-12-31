package com.platform.mediacontent.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "media_assets")
public class MediaAssetEntity {

    @Id
    private String id;

    @Column(name = "original_file_name", nullable = false)
    private String originalFileName;

    @Column(name = "storage_path", nullable = false, length = 500)
    private String storagePath;

    @Column(nullable = false, length = 50)
    private String codec;

    @Column(name = "duration_seconds", nullable = false)
    private int durationSeconds;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(name = "manifest_url", length = 500)
    private String manifestUrl;

    @OneToMany(mappedBy = "mediaAsset", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<EncodingProfileEntity> profiles = new ArrayList<>();

    public MediaAssetEntity() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getOriginalFileName() { return originalFileName; }
    public void setOriginalFileName(String originalFileName) { this.originalFileName = originalFileName; }
    public String getStoragePath() { return storagePath; }
    public void setStoragePath(String storagePath) { this.storagePath = storagePath; }
    public String getCodec() { return codec; }
    public void setCodec(String codec) { this.codec = codec; }
    public int getDurationSeconds() { return durationSeconds; }
    public void setDurationSeconds(int durationSeconds) { this.durationSeconds = durationSeconds; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getManifestUrl() { return manifestUrl; }
    public void setManifestUrl(String manifestUrl) { this.manifestUrl = manifestUrl; }
    public List<EncodingProfileEntity> getProfiles() { return profiles; }
    public void setProfiles(List<EncodingProfileEntity> profiles) { this.profiles = profiles; }
}