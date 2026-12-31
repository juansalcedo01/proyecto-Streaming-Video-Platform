package com.platform.mediacontent.interfaces.rest;

import com.platform.mediacontent.domain.exception.MediaAssetNotFoundException;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;

@Hidden
@RestControllerAdvice(basePackages = "com.platform.mediacontent")
public class MediaContentExceptionHandler {

    @ExceptionHandler(MediaAssetNotFoundException.class)
    public ResponseEntity<?> handleNotFound(MediaAssetNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                "timestamp", Instant.now().toString(),
                "status", 404,
                "error", "Not Found",
                "message", ex.getMessage()
        ));
    }
}