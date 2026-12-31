package com.platform.mediacontent.infrastructure.persistence.jpa;

import com.platform.mediacontent.domain.model.*;
import com.platform.mediacontent.domain.repository.MediaAssetRepository;
import com.platform.mediacontent.infrastructure.persistence.entity.EncodingProfileEntity;
import com.platform.mediacontent.infrastructure.persistence.entity.MediaAssetEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class MediaAssetRepositoryAdapter implements MediaAssetRepository {

    private final SpringDataMediaAssetRepository jpaRepository;

    public MediaAssetRepositoryAdapter(SpringDataMediaAssetRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public MediaAsset save(MediaAsset domain) {
        MediaAssetEntity entity = new MediaAssetEntity();
        entity.setId(domain.getId());
        entity.setOriginalFileName(domain.getOriginalFileName());
        entity.setStoragePath(domain.getStoragePath());
        entity.setCodec(domain.getCodec());
        entity.setDurationSeconds(domain.getDurationSeconds());
        entity.setStatus(domain.getStatus().name());
        entity.setManifestUrl(domain.getManifest() != null ? domain.getManifest().manifestUrl() : null);

        var profileEntities = domain.getProfiles().stream().map(p -> {
            EncodingProfileEntity pe = new EncodingProfileEntity();
            pe.setId(p.id());
            pe.setMediaAsset(entity);
            pe.setResolution(p.resolution());
            pe.setBitrateKbps(p.bitrateKbps());
            pe.setVideoCodec(p.videoCodec());
            pe.setFilePath(p.filePath());
            return pe;
        }).toList();
        entity.setProfiles(profileEntities);

        return toDomain(jpaRepository.save(entity));
    }

    @Override
    public Optional<MediaAsset> findById(String id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    private MediaAsset toDomain(MediaAssetEntity e) {
        var profiles = e.getProfiles().stream()
                .map(pe -> new EncodingProfile(
                        pe.getId(), pe.getResolution(), pe.getBitrateKbps(),
                        pe.getVideoCodec(), pe.getFilePath()))
                .toList();

        return new MediaAsset(
                e.getId(),
                e.getOriginalFileName(),
                e.getStoragePath(),
                e.getCodec(),
                e.getDurationSeconds(),
                AssetStatus.valueOf(e.getStatus()),
                e.getManifestUrl() != null ? new FileStreamManifest(e.getManifestUrl()) : null,
                profiles
        );
    }
}