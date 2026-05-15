package com.utec.rideshare.review.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateReviewRequest(
        @NotNull(message = "El rideId es obligatorio") Long rideId,
        @NotNull(message = "El reviewerId es obligatorio") Long reviewerId,
        @NotNull(message = "El rating es obligatorio")
        @Min(value = 1, message = "El rating minimo es 1")
        @Max(value = 5, message = "El rating maximo es 5") Integer rating,
        @NotBlank(message = "El comentario es obligatorio")
        @Size(max = 500, message = "El comentario debe tener maximo 500 caracteres") String comment
) {
}
