package com.platform.catalogue.application.service;

import com.platform.catalogue.application.command.CreateTitleCommand;
import com.platform.catalogue.application.dto.MediaTitleResponse;
import com.platform.catalogue.application.dto.TrendingTitleDto;
import com.platform.catalogue.application.port.AdminAuthorizationPort;
import com.platform.catalogue.domain.exception.TitleNotFoundException;
import com.platform.catalogue.domain.model.*;
import com.platform.catalogue.domain.repository.MediaTitleRepository;
import com.platform.catalogue.infrastructure.persistence.criteria.MediaTitleCriteriaRepository;
import com.platform.catalogue.infrastructure.persistence.jdbc.CatalogueFeedJdbcRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CatalogueApplicationServiceImpl implements CatalogueApplicationService {
    private final MediaTitleRepository repository;
    private final CatalogueFeedJdbcRepository feedJdbcRepository;
    private final MediaTitleCriteriaRepository criteriaRepository;
    private final AdminAuthorizationPort adminAuthPort;

    public CatalogueApplicationServiceImpl(
            MediaTitleRepository repository,
            CatalogueFeedJdbcRepository feedJdbcRepository,
            MediaTitleCriteriaRepository criteriaRepository,
            AdminAuthorizationPort adminAuthPort) {
        this.repository = repository;
        this.feedJdbcRepository = feedJdbcRepository;
        this.criteriaRepository = criteriaRepository;
        this.adminAuthPort = adminAuthPort;
    }

    @Override
    @Transactional
    @CacheEvict(value = "trendingTitles", allEntries = true)
    public String createMediaTitle(CreateTitleCommand cmd, String adminUserId) {
        adminAuthPort.verifyPermission(adminUserId, "CONTENT_MANAGER");

        if (repository.existsByTitle(cmd.title())) {
            throw new IllegalArgumentException("Ya existe un título con ese nombre");
        }

        Set<Genre> genres = cmd.genres().stream()
                .map(Genre::new)
                .collect(Collectors.toSet());

        MediaTitle mediaTitle = new MediaTitle(
                null,
                cmd.title(),
                cmd.synopsis(),
                cmd.releaseYear(),
                MediaType.valueOf(cmd.mediaType().trim().toUpperCase()),
                PublishStatus.DRAFT,
                new MediaAssetId(cmd.mediaAssetId()),
                genres,
                cmd.castMembers()
        );

        MediaTitle saved = repository.save(mediaTitle);
        return saved.getId();
    }

    @Override
    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "trendingTitles", allEntries = true),
            @CacheEvict(value = "publishedTitles", key = "#titleId")
    })
    public void publishMediaTitle(String titleId, String adminUserId) {
        adminAuthPort.verifyPermission(adminUserId, "CONTENT_MANAGER");

        MediaTitle mediaTitle = repository.findById(titleId)
                .orElseThrow(() -> new TitleNotFoundException("Título no encontrado con ID: " + titleId));

        mediaTitle.publish();
        repository.save(mediaTitle);
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "publishedTitles", key = "#id")
    public MediaTitleResponse getPublishedTitleById(String id) {
        MediaTitle mediaTitle = repository.findById(id)
                .filter(MediaTitle::isPublished)
                .orElseThrow(() -> new TitleNotFoundException("Título publicado no encontrado con ID: " + id));

        return toResponse(mediaTitle);
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable("trendingTitles")
    public List<TrendingTitleDto> getTrendingTitles() {
        return feedJdbcRepository.findPublishedTrending(10);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MediaTitleResponse> searchTitles(String titleFilter, String genre, Integer releaseYear, String status) {
        return criteriaRepository.searchDynamic(titleFilter, genre, releaseYear, status).stream()
                .map(this::toResponse)
                .toList();
    }

    private MediaTitleResponse toResponse(MediaTitle m) {
        Set<String> genreNames = m.getGenres().stream()
                .map(Genre::name)
                .collect(Collectors.toSet());

        return new MediaTitleResponse(
                m.getId(),
                m.getTitle(),
                m.getSynopsis(),
                m.getReleaseYear(),
                m.getMediaType().name(),
                m.getStatus().name(),
                m.getMediaAssetId().value(),
                genreNames,
                m.getCastMembers()
        );
    }
}