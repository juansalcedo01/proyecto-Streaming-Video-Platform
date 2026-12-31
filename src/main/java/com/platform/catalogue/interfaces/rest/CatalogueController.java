package com.platform.catalogue.interfaces.rest;

import com.platform.catalogue.application.command.CreateTitleCommand;
import com.platform.catalogue.application.dto.MediaTitleResponse;
import com.platform.catalogue.application.dto.TrendingTitleDto;
import com.platform.catalogue.application.service.CatalogueApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/catalogue")
@Tag(name = "Catalogue", description = "Gestión y consulta pública del catálogo multimedia")
public class CatalogueController {

    private final CatalogueApplicationService service;

    public CatalogueController(CatalogueApplicationService service) {
        this.service = service;
    }

    @PostMapping("/titles")
    @Operation(summary = "Crear un nuevo título (Admin)")
    @ApiResponse(responseCode = "201", description = "Título creado en estado DRAFT")
    @ApiResponse(responseCode = "400", description = "Datos inválidos o título duplicado")
    public ResponseEntity<?> createTitle(
            @RequestHeader(value = "X-Admin-Id", defaultValue = "admin-1") String adminId,
            @Valid @RequestBody CreateTitleCommand command) {
        String id = service.createMediaTitle(command, adminId);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", id));
    }

    @PatchMapping("/titles/{id}/publish")
    @Operation(summary = "Publicar un título para hacerlo visible al público")
    @ApiResponse(responseCode = "204", description = "Título publicado exitosamente")
    @ApiResponse(responseCode = "404", description = "Título no encontrado")
    public ResponseEntity<Void> publishTitle(
            @PathVariable String id,
            @RequestHeader(value = "X-Admin-Id", defaultValue = "admin-1") String adminId) {
        service.publishMediaTitle(id, adminId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/titles/{id}")
    @Operation(summary = "Obtener detalle de un título publicado (con caché)")
    @ApiResponse(responseCode = "200", description = "Detalle del título encontrado")
    @ApiResponse(responseCode = "404", description = "Título no encontrado o no publicado")
    public ResponseEntity<MediaTitleResponse> getPublishedTitleById(@PathVariable String id) {
        return ResponseEntity.ok(service.getPublishedTitleById(id));
    }

    @GetMapping("/trending")
    @Operation(summary = "Listar títulos publicados en tendencia (JDBC + caché)")
    @ApiResponse(responseCode = "200", description = "Lista de tendencias obtenida")
    public ResponseEntity<List<TrendingTitleDto>> getTrendingTitles() {
        return ResponseEntity.ok(service.getTrendingTitles());
    }

    @GetMapping("/search")
    @Operation(summary = "Buscar títulos aplicando filtros dinámicos opcionales (Criteria API)")
    @ApiResponse(responseCode = "200", description = "Resultados de búsqueda")
    public ResponseEntity<List<MediaTitleResponse>> searchTitles(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) Integer releaseYear,
            @RequestParam(required = false) String status) {
        return ResponseEntity.ok(service.searchTitles(title, genre, releaseYear, status));
    }
}