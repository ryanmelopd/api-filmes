package com.melo.api_filmes.dto.response;

import com.melo.api_filmes.database.model.FilmeEntity;

public record FilmeResponseDto(
        Long id,
        String titulo,
        String genero,
        Integer anoDeLancamento,
        Double notaIMDB
) {

    public static FilmeResponseDto fromEntity(FilmeEntity filme) {
        return new FilmeResponseDto(
                filme.getId(),
                filme.getTitulo(),
                filme.getGenero(),
                filme.getAnoDeLancamento(),
                filme.getNotaIMDB()
        );
    }
}