package com.platform.mediacontent.application.command;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record AddEncodingProfileCommand(
        @NotBlank(message = "La resolución es obligatoria (480p, 720p, 1080p, 4K)") String resolution,
        @Min(value = 300, message = "Bitrate mínimo 300 kbps") int bitrateKbps,
        @NotBlank(message = "El códec de video es obligatorio") String videoCodec,
        @NotBlank(message = "La ruta de salida es obligatoria") String filePath
) {}