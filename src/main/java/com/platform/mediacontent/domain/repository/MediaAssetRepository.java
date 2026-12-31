package com.platform.mediacontent.domain.repository;

import com.platform.mediacontent.domain.model.MediaAsset;
import java.util.Optional;

public interface MediaAssetRepository {
    MediaAsset save(MediaAsset asset);
    Optional<MediaAsset> findById(String id);
}