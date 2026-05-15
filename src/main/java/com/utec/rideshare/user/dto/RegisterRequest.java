package com.utec.rideshare.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "El username es obligatorio") String username,
        @Email(message = "El formato del email es incorrecto")
        @NotBlank(message = "El email es obligatorio") String email,
        @NotBlank(message = "El password es obligatorio")
        @Size(min = 8, message = "El password debe tener al menos 8 caracteres") String password
) {
}
