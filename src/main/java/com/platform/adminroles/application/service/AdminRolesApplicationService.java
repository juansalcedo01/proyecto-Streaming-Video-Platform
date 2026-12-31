package com.platform.adminroles.application.service;

import com.platform.adminroles.application.command.CreateAdminUserCommand;
import com.platform.adminroles.application.dto.AdminUserResponse;
import com.platform.adminroles.application.dto.AuditLogResponse;
import com.platform.adminroles.domain.exception.AdminUserNotFoundException;
import com.platform.adminroles.domain.model.AdminUser;
import com.platform.adminroles.domain.model.AuditLog;
import com.platform.adminroles.domain.model.Role;
import com.platform.adminroles.domain.repository.AdminUserRepository;
import com.platform.adminroles.domain.repository.AuditLogRepository;
import com.platform.adminroles.domain.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AdminRolesApplicationService {

    private final AdminUserRepository adminUserRepository;
    private final RoleRepository roleRepository;
    private final AuditLogRepository auditLogRepository;

    public AdminRolesApplicationService(AdminUserRepository adminUserRepository,
                                        RoleRepository roleRepository,
                                        AuditLogRepository auditLogRepository) {
        this.adminUserRepository = adminUserRepository;
        this.roleRepository = roleRepository;
        this.auditLogRepository = auditLogRepository;
    }

    @Transactional
    public String createAdminUser(CreateAdminUserCommand cmd, String actorAdminId) {
        verifyPermission(actorAdminId, "ADMIN_MANAGER");

        if (adminUserRepository.existsByUsername(cmd.username())) {
            throw new IllegalArgumentException("Ya existe un admin con ese username");
        }

        Set<Role> roles = cmd.roleNames().stream()
                .map(name -> roleRepository.findByName(name.trim().toUpperCase())
                        .orElseThrow(() -> new IllegalArgumentException("Rol no encontrado: " + name)))
                .collect(Collectors.toSet());

        AdminUser newAdmin = new AdminUser(null, cmd.username(), cmd.email(), true, roles);
        AdminUser saved = adminUserRepository.save(newAdmin);

        recordAudit(actorAdminId, "CREATE_ADMIN_USER", "AdminUser", saved.getId(),
                "Creado admin " + saved.getUsername());
        return saved.getId();
    }

    @Transactional
    public void verifyPermission(String adminUserId, String requiredPermission) {
        AdminUser admin = adminUserRepository.findById(adminUserId)
                .orElseThrow(() -> new SecurityException("Administrador no encontrado: " + adminUserId));

        if (!admin.hasPermission(requiredPermission)) {
            recordAudit(adminUserId, "ACCESS_DENIED", "Permission", requiredPermission,
                    "Intento de acceso sin permiso requerido");
            throw new SecurityException("Acceso denegado: falta el permiso " + requiredPermission);
        }
    }

    @Transactional
    public void recordAudit(String adminUserId, String action, String resourceType,
                            String resourceId, String details) {
        auditLogRepository.save(new AuditLog(null, adminUserId, action, resourceType, resourceId, details, null));
    }

    @Transactional(readOnly = true)
    public AdminUserResponse getAdminById(String id) {
        AdminUser admin = adminUserRepository.findById(id)
                .orElseThrow(() -> new AdminUserNotFoundException("Admin no encontrado: " + id));
        return new AdminUserResponse(
                admin.getId(),
                admin.getUsername(),
                admin.getEmail(),
                admin.isActive(),
                admin.getRoles().stream().map(Role::getName).collect(Collectors.toSet())
        );
    }

    @Transactional(readOnly = true)
    public List<AuditLogResponse> getAuditLogsByAdmin(String adminUserId) {
        return auditLogRepository.findByAdminUserId(adminUserId).stream()
                .map(a -> new AuditLogResponse(a.id(), a.adminUserId(), a.action(),
                        a.resourceType(), a.resourceId(), a.details(), a.createdAt()))
                .toList();
    }
}