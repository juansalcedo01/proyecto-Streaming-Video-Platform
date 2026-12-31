package com.platform.catalogue.infrastructure.persistence.jpa;

import com.platform.catalogue.infrastructure.persistence.entity.GenreEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SpringDataGenreRepository extends JpaRepository<GenreEntity, String> {
    Optional<GenreEntity> findByName(String name);
}