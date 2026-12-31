package com.platform.adminroles.application.command;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.Set;

public record CreateAdminUserCommand(
        @NotBlank(message = "El username es obligatorio") String username,
        @Email(message = "Email inválido") @NotBlank String email,
        @NotEmpty(message = "Debe asignar al menos un rol") Set<String> roleNames
) {}