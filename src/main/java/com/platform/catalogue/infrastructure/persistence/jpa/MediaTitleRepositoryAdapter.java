package com.platform.catalogue.infrastructure.persistence.jpa;

import com.platform.catalogue.domain.model.*;
import com.platform.catalogue.domain.repository.MediaTitleRepository;
import com.platform.catalogue.infrastructure.persistence.entity.GenreEntity;
import com.platform.catalogue.infrastructure.persistence.entity.MediaTitleEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
public class MediaTitleRepositoryAdapter implements MediaTitleRepository {

    private final SpringDataMediaTitleRepository jpaRepository;
    private final SpringDataGenreRepository genreRepository;

    public MediaTitleRepositoryAdapter(SpringDataMediaTitleRepository jpaRepository,
                                       SpringDataGenreRepository genreRepository) {
        this.jpaRepository = jpaRepository;
        this.genreRepository = genreRepository;
    }

    @Override
    public MediaTitle save(MediaTitle domain) {
        MediaTitleEntity entity = new MediaTitleEntity();
        entity.setId(domain.getId());
        entity.setTitle(domain.getTitle());
        entity.setSynopsis(domain.getSynopsis());
        entity.setReleaseYear(domain.getReleaseYear());
        entity.setMediaType(domain.getMediaType().name());
        entity.setPublishStatus(domain.getStatus().name());
        entity.setMediaAssetId(domain.getMediaAssetId().value());
        entity.setCastMembers(domain.getCastMembers());

        Set<GenreEntity> genreEntities = domain.getGenres().stream()
                .map(g -> genreRepository.findByName(g.name())
                        .orElseGet(() -> genreRepository.save(new GenreEntity(g.name()))))
                .collect(Collectors.toSet());
        entity.setGenres(genreEntities);

        MediaTitleEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<MediaTitle> findById(String id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public boolean existsByTitle(String title) {
        return jpaRepository.existsByTitle(title);
    }

    private MediaTitle toDomain(MediaTitleEntity e) {
        return new MediaTitle(
                e.getId(),
                e.getTitle(),
                e.getSynopsis(),
                e.getReleaseYear(),
                MediaType.valueOf(e.getMediaType()),
                PublishStatus.valueOf(e.getPublishStatus()),
                new MediaAssetId(e.getMediaAssetId()),
                e.getGenres().stream().map(g -> new Genre(g.getName())).collect(Collectors.toSet()),
                e.getCastMembers()
        );
    }
}