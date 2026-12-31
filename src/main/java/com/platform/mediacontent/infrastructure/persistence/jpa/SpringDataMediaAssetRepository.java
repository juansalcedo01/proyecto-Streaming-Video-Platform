package com.platform.mediacontent.infrastructure.persistence.jpa;

import com.platform.mediacontent.infrastructure.persistence.entity.MediaAssetEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataMediaAssetRepository extends JpaRepository<MediaAssetEntity, String> {
}