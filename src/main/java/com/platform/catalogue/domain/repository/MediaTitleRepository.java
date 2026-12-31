package com.platform.catalogue.domain.repository;

import com.platform.catalogue.domain.model.MediaTitle;
import java.util.Optional;

public interface MediaTitleRepository {
    MediaTitle save(MediaTitle mediaTitle);
    Optional<MediaTitle> findById(String id);
    boolean existsByTitle(String title);
}