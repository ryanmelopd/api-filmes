package com.melo.api_filmes.dto.patch;

public record FilmePatchDto(
        String titulo,
        String genero,
        Integer anoDeLancamento,
        Double notaIMDB
) {
}
