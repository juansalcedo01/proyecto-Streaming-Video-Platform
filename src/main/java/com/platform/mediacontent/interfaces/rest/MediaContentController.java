package com.platform.mediacontent.interfaces.rest;

import com.platform.mediacontent.application.command.AddEncodingProfileCommand;
import com.platform.mediacontent.application.command.RegisterMediaAssetCommand;
import com.platform.mediacontent.application.service.MediaContentApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/media-content")
@Tag(name = "MediaContent", description = "Gestión técnica de archivos MP4, perfiles de codificación y manifiestos")
public class MediaContentController {

    private final MediaContentApplicationService service;

    public MediaContentController(MediaContentApplicationService service) {
        this.service = service;
    }

    @PostMapping("/assets")
    @Operation(summary = "Registrar metadatos técnicos de un archivo MP4")
    public ResponseEntity<?> registerAsset(@Valid @RequestBody RegisterMediaAssetCommand command) {
        String id = service.registerAsset(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", id));
    }

    @PostMapping("/assets/{id}/profiles")
    @Operation(summary = "Agregar perfil de bitrate/resolución adaptativa (480p, 720p, 1080p, 4K)")
    public ResponseEntity<?> addProfile(@PathVariable String id,
                                        @Valid @RequestBody AddEncodingProfileCommand command) {
        return ResponseEntity.ok(service.addEncodingProfile(id, command));
    }

    @PatchMapping("/assets/{id}/manifest")
    @Operation(summary = "Publicar manifiesto de streaming (.m3u8 / .mpd) y marcar READY")
    public ResponseEntity<?> publishManifest(@PathVariable String id,
                                             @RequestParam String manifestUrl) {
        return ResponseEntity.ok(service.finalizeStreamManifest(id, manifestUrl));
    }

    @GetMapping("/assets/{id}")
    @Operation(summary = "Consultar metadatos técnicos y perfiles de un MediaAsset")
    public ResponseEntity<?> getAssetById(@PathVariable String id) {
        return ResponseEntity.ok(service.getAssetById(id));
    }
}