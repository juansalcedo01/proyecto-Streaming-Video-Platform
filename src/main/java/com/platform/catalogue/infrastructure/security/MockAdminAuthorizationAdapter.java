package com.platform.catalogue.infrastructure.security;

import com.platform.catalogue.application.port.AdminAuthorizationPort;
import org.springframework.stereotype.Component;

@Component
public class MockAdminAuthorizationAdapter implements AdminAuthorizationPort {

    @Override
    public void verifyPermission(String adminUserId, String permission) {
        if (adminUserId == null || adminUserId.isBlank()) {
            throw new SecurityException("Acceso denegado: se requiere identificador de administrador");
        }
    }
}