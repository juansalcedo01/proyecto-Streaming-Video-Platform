package com.platform.adminroles.interfaces.rest;

import com.platform.adminroles.domain.exception.AdminUserNotFoundException;
import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.Instant;
import java.util.Map;

@Hidden
@RestControllerAdvice(basePackages = "com.platform.adminroles")
public class AdminRolesExceptionHandler {
    @ExceptionHandler(AdminUserNotFoundException.class)
    public ResponseEntity<?> handleNotFound(AdminUserNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                "timestamp", Instant.now().toString(),
                "status", 404,
                "error", "Not Found",
                "message", ex.getMessage()
        ));
    }
}