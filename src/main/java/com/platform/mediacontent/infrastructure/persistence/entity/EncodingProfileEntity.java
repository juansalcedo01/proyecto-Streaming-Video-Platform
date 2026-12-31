package com.platform.mediacontent.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "encoding_profiles")
public class EncodingProfileEntity {

    @Id
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "media_asset_id", nullable = false)
    private MediaAssetEntity mediaAsset;

    @Column(nullable = false, length = 20)
    private String resolution;

    @Column(name = "bitrate_kbps", nullable = false)
    private int bitrateKbps;

    @Column(name = "video_codec", nullable = false, length = 50)
    private String videoCodec;

    @Column(name = "file_path", nullable = false, length = 500)
    private String filePath;

    public EncodingProfileEntity() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public MediaAssetEntity getMediaAsset() { return mediaAsset; }
    public void setMediaAsset(MediaAssetEntity mediaAsset) { this.mediaAsset = mediaAsset; }
    public String getResolution() { return resolution; }
    public void setResolution(String resolution) { this.resolution = resolution; }
    public int getBitrateKbps() { return bitrateKbps; }
    public void setBitrateKbps(int bitrateKbps) { this.bitrateKbps = bitrateKbps; }
    public String getVideoCodec() { return videoCodec; }
    public void setVideoCodec(String videoCodec) { this.videoCodec = videoCodec; }
    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
}