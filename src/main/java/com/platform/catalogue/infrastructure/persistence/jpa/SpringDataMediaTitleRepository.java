package com.platform.catalogue.infrastructure.persistence.jpa;

import com.platform.catalogue.infrastructure.persistence.entity.MediaTitleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataMediaTitleRepository extends JpaRepository<MediaTitleEntity, String> {
    boolean existsByTitle(String title);
}