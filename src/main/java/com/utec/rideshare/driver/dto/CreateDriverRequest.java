package com.utec.rideshare.driver.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CreateDriverRequest(
        @NotNull(message = "El userId es obligatorio") Long userId,
        @NotBlank(message = "El numero de licencia es obligatorio")
        @Pattern(regexp = "^[A-Z0-9-]{6,20}$", message = "La licencia debe tener entre 6 y 20 caracteres validos") String licenseNumber
) {
}
