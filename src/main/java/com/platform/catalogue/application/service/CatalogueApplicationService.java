package com.platform.catalogue.application.service;

import com.platform.catalogue.application.command.CreateTitleCommand;
import com.platform.catalogue.application.dto.MediaTitleResponse;
import com.platform.catalogue.application.dto.TrendingTitleDto;
import java.util.List;

/**
 * Servicio de aplicación que gestiona las operaciones del catálogo.
 * Maneja la creación, publicación y consulta de MediaTitles.
 */
public interface CatalogueApplicationService {

    /**
     * Crea un nuevo MediaTitle en el catálogo.
     *
     * @param command     Comando con título, sinopsis, géneros y referencia multimedia.
     * @param adminUserId Identificador del administrador que ejecuta la acción.
     * @return Identificador único del MediaTitle creado.
     * @throws IllegalArgumentException si el título ya existe.
     */
    String createMediaTitle(CreateTitleCommand command, String adminUserId);

    /**
     * Publica un título existente para que sea visible al público.
     *
     * @param titleId     Identificador del título.
     * @param adminUserId Identificador del administrador.
     */
    void publishMediaTitle(String titleId, String adminUserId);

    /**
     * Recupera un título publicado por su ID (Caso de Uso 1, con caché).
     *
     * @param id Identificador del título.
     * @return DTO con la información visible para el usuario.
     */
    MediaTitleResponse getPublishedTitleById(String id);

    List<TrendingTitleDto> getTrendingTitles();

    List<MediaTitleResponse> searchTitles(String titleFilter, String genre, Integer releaseYear, String status);
}