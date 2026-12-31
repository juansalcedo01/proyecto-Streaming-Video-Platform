package com.platform.adminroles.application.dto;

import java.util.Set;

public record AdminUserResponse(
        String id,
        String username,
        String email,
        boolean active,
        Set<String> roles
) {}