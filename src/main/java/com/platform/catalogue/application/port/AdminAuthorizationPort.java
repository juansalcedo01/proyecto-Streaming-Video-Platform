package com.platform.catalogue.application.port;

public interface AdminAuthorizationPort {
    void verifyPermission(String adminUserId, String permission);
}