package com.melo.api_filmes.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record FilmeRequestDto(
        @NotBlank String titulo,
        @NotBlank String genero,
        @NotNull @Positive Integer anoDeLancamento,
        @NotNull @PositiveOrZero Double notaIMDB
) {
}
