package com.platform.mediacontent.application.command;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record RegisterMediaAssetCommand(
        @NotBlank(message = "El nombre del archivo MP4 es obligatorio") String originalFileName,
        @NotBlank(message = "La ruta de almacenamiento es obligatoria") String storagePath,
        @NotBlank(message = "El códec es obligatorio") String codec,
        @Min(value = 1, message = "La duración debe ser mayor a 0") int durationSeconds
) {}