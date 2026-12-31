package com.platform.catalogue.infrastructure.persistence.criteria;

import com.platform.catalogue.domain.model.*;
import com.platform.catalogue.infrastructure.persistence.entity.GenreEntity;
import com.platform.catalogue.infrastructure.persistence.entity.MediaTitleEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.*;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class MediaTitleCriteriaRepository {

    private final EntityManager em;

    public MediaTitleCriteriaRepository(EntityManager em) {
        this.em = em;
    }

    public List<MediaTitle> searchDynamic(String titleFilter, String genre, Integer releaseYear, String status) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<MediaTitleEntity> cq = cb.createQuery(MediaTitleEntity.class);
        Root<MediaTitleEntity> root = cq.from(MediaTitleEntity.class);
        List<Predicate> predicates = new ArrayList<>();

        if (titleFilter != null && !titleFilter.isBlank()) {
            predicates.add(cb.like(cb.lower(root.get("title")), "%" + titleFilter.toLowerCase() + "%"));
        }
        if (releaseYear != null) {
            predicates.add(cb.equal(root.get("releaseYear"), releaseYear));
        }
        if (status != null && !status.isBlank()) {
            predicates.add(cb.equal(root.get("publishStatus"), status.toUpperCase()));
        }
        if (genre != null && !genre.isBlank()) {
            Join<MediaTitleEntity, GenreEntity> genreJoin = root.join("genres");
            predicates.add(cb.equal(genreJoin.get("name"), genre.toUpperCase()));
        }

        cq.where(predicates.toArray(new Predicate[0])).distinct(true);

        return em.createQuery(cq).getResultList().stream()
                .map(e -> new MediaTitle(
                        e.getId(),
                        e.getTitle(),
                        e.getSynopsis(),
                        e.getReleaseYear(),
                        MediaType.valueOf(e.getMediaType()),
                        PublishStatus.valueOf(e.getPublishStatus()),
                        new MediaAssetId(e.getMediaAssetId()),
                        e.getGenres().stream().map(g -> new Genre(g.getName())).collect(Collectors.toSet()),
                        e.getCastMembers()
                ))
                .toList();
    }
}