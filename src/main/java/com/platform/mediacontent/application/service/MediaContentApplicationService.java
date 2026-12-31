package com.platform.mediacontent.application.service;

import com.platform.mediacontent.application.command.AddEncodingProfileCommand;
import com.platform.mediacontent.application.command.RegisterMediaAssetCommand;
import com.platform.mediacontent.application.dto.MediaAssetResponse;
import com.platform.mediacontent.domain.exception.MediaAssetNotFoundException;
import com.platform.mediacontent.domain.model.*;
import com.platform.mediacontent.domain.repository.MediaAssetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MediaContentApplicationService {

    private final MediaAssetRepository repository;

    public MediaContentApplicationService(MediaAssetRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public String registerAsset(RegisterMediaAssetCommand cmd) {
        MediaAsset asset = new MediaAsset(
                null,
                cmd.originalFileName(),
                cmd.storagePath(),
                cmd.codec(),
                cmd.durationSeconds(),
                AssetStatus.UPLOADED,
                null,
                null
        );
        return repository.save(asset).getId();
    }

    @Transactional
    public MediaAssetResponse addEncodingProfile(String assetId, AddEncodingProfileCommand cmd) {
        MediaAsset asset = repository.findById(assetId)
                .orElseThrow(() -> new MediaAssetNotFoundException("MediaAsset no encontrado: " + assetId));

        EncodingProfile profile = new EncodingProfile(
                null, cmd.resolution(), cmd.bitrateKbps(), cmd.videoCodec(), cmd.filePath()
        );
        asset.addEncodingProfile(profile);
        return toResponse(repository.save(asset));
    }

    @Transactional
    public MediaAssetResponse finalizeStreamManifest(String assetId, String manifestUrl) {
        MediaAsset asset = repository.findById(assetId)
                .orElseThrow(() -> new MediaAssetNotFoundException("MediaAsset no encontrado: " + assetId));

        asset.markAsReady(manifestUrl);
        return toResponse(repository.save(asset));
    }

    @Transactional(readOnly = true)
    public MediaAssetResponse getAssetById(String assetId) {
        MediaAsset asset = repository.findById(assetId)
                .orElseThrow(() -> new MediaAssetNotFoundException("MediaAsset no encontrado: " + assetId));
        return toResponse(asset);
    }

    private MediaAssetResponse toResponse(MediaAsset asset) {
        var profileDtos = asset.getProfiles().stream()
                .map(p -> new MediaAssetResponse.ProfileDto(
                        p.id(), p.resolution(), p.bitrateKbps(), p.videoCodec(), p.filePath()))
                .toList();

        return new MediaAssetResponse(
                asset.getId(),
                asset.getOriginalFileName(),
                asset.getStoragePath(),
                asset.getCodec(),
                asset.getDurationSeconds(),
                asset.getStatus().name(),
                asset.getManifest() != null ? asset.getManifest().manifestUrl() : null,
                profileDtos
        );
    }
}