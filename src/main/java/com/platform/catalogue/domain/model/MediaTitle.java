package com.platform.catalogue.domain.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class MediaTitle {
    private final String id;
    private String title;
    private String synopsis;
    private int releaseYear;
    private final MediaType mediaType;
    private PublishStatus status;
    private MediaAssetId mediaAssetId;
    private final Set<Genre> genres;
    private String castMembers;

    public MediaTitle(String id, String title, String synopsis, int releaseYear,
                      MediaType mediaType, PublishStatus status,
                      MediaAssetId mediaAssetId, Set<Genre> genres, String castMembers) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("El título es obligatorio");
        }
        if (releaseYear < 1888) {
            throw new IllegalArgumentException("Año de lanzamiento inválido");
        }
        this.id = (id == null || id.isBlank()) ? UUID.randomUUID().toString() : id;
        this.title = title.trim();
        this.synopsis = synopsis;
        this.releaseYear = releaseYear;
        this.mediaType = mediaType;
        this.status = (status == null) ? PublishStatus.DRAFT : status;
        this.mediaAssetId = mediaAssetId;
        this.genres = new HashSet<>(genres != null ? genres : Set.of());
        this.castMembers = castMembers;
    }

    // Regla de negocio: solo se puede publicar si tiene sinopsis y al menos un género
    public void publish() {
        if (this.synopsis == null || this.synopsis.isBlank()) {
            throw new IllegalStateException("No se puede publicar sin sinopsis");
        }
        if (this.genres.isEmpty()) {
            throw new IllegalStateException("Debe tener al menos un género");
        }
        this.status = PublishStatus.PUBLISHED;
    }

    public boolean isPublished() {
        return this.status == PublishStatus.PUBLISHED;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getSynopsis() { return synopsis; }
    public int getReleaseYear() { return releaseYear; }
    public MediaType getMediaType() { return mediaType; }
    public PublishStatus getStatus() { return status; }
    public MediaAssetId getMediaAssetId() { return mediaAssetId; }
    public Set<Genre> getGenres() { return Collections.unmodifiableSet(genres); }
    public String getCastMembers() { return castMembers; }
}