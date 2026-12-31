package com.platform.adminroles.interfaces.rest;

import com.platform.adminroles.application.command.CreateAdminUserCommand;
import com.platform.adminroles.application.service.AdminRolesApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin-roles")
@Tag(name = "AdminRoles", description = "Cuentas administrativas, roles, permisos y auditoría")
public class AdminRolesController {

    private final AdminRolesApplicationService service;

    public AdminRolesController(AdminRolesApplicationService service) {
        this.service = service;
    }

    @PostMapping("/admins")
    @Operation(summary = "Crear cuenta administrativa y asignar roles")
    public ResponseEntity<?> createAdmin(
            @RequestHeader(value = "X-Admin-Id", defaultValue = "admin-1") String actorAdminId,
            @Valid @RequestBody CreateAdminUserCommand command) {
        String id = service.createAdminUser(command, actorAdminId);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", id));
    }

    @GetMapping("/admins/{id}")
    @Operation(summary = "Consultar cuenta administrativa y sus roles")
    public ResponseEntity<?> getAdminById(@PathVariable String id) {
        return ResponseEntity.ok(service.getAdminById(id));
    }

    @GetMapping("/admins/{id}/audit-logs")
    @Operation(summary = "Consultar historial de auditoría de un administrador")
    public ResponseEntity<?> getAuditLogs(@PathVariable String id) {
        return ResponseEntity.ok(service.getAuditLogsByAdmin(id));
    }
}