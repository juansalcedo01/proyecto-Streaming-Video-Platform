package com.platform.catalogue.application.command;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.Set;

public record CreateTitleCommand(
        @NotBlank(message = "El título es obligatorio") String title,
        @NotBlank(message = "La sinopsis es obligatoria") String synopsis,
        @Min(value = 1888, message = "Año inválido") int releaseYear,
        @NotBlank(message = "El tipo debe ser MOVIE o SERIES") String mediaType,
        @NotBlank(message = "El mediaAssetId es obligatorio") String mediaAssetId,
        @NotEmpty(message = "Debe incluir al menos un género") Set<String> genres,
        String castMembers
) {}