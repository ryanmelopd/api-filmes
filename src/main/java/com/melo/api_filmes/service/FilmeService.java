package com.melo.api_filmes.service;

import com.melo.api_filmes.database.model.FilmeEntity;
import com.melo.api_filmes.database.repository.FilmeRepository;
import com.melo.api_filmes.dto.patch.FilmePatchDto;
import com.melo.api_filmes.dto.request.FilmeRequestDto;
import com.melo.api_filmes.dto.response.FilmeResponseDto;
import com.melo.api_filmes.exception.FilmeNaoEncontradoException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FilmeService {

    private static final double NOTA_MINIMA_MELHORES_AVALIADOS = 8.0;

    private final FilmeRepository filmeRepository;

    public List<FilmeResponseDto> listarTodos() {
        return filmeRepository
                .findAll()
                .stream()
                .map(FilmeResponseDto::fromEntity)
                .toList();
    }

    public FilmeResponseDto buscarFilmePorId(Long id) {
        return FilmeResponseDto.fromEntity(buscarEntidadePorId(id));
    }

    public List<FilmeResponseDto> listarFilmesMaisBemAvaliados() {
        return filmeRepository.findByNotaIMDBGreaterThanEqual(NOTA_MINIMA_MELHORES_AVALIADOS).stream()
                .map(FilmeResponseDto::fromEntity)
                .toList();
    }

    public FilmeResponseDto listarFilmeMelhorAvaliado() {
        FilmeEntity filme = filmeRepository.findFirstByNotaIMDBIsNotNullOrderByNotaIMDBDesc()
                .orElseThrow(() -> new FilmeNaoEncontradoException("Nenhum filme com nota cadastrado"));
        return FilmeResponseDto.fromEntity(filme);
    }

    public FilmeResponseDto listarFilmePiorAvaliado() {
        FilmeEntity filme = filmeRepository.findFirstByNotaIMDBIsNotNullOrderByNotaIMDBAsc()
                .orElseThrow(() -> new FilmeNaoEncontradoException("Nenhum filme com nota cadastrado"));
        return FilmeResponseDto.fromEntity(filme);
    }

    @Transactional
    public FilmeResponseDto criarFilme(FilmeRequestDto dto) {
        FilmeEntity filme = FilmeEntity.builder()
                .titulo(dto.titulo())
                .genero(dto.genero())
                .anoDeLancamento(dto.anoDeLancamento())
                .notaIMDB(dto.notaIMDB())
                .build();

        return FilmeResponseDto.fromEntity(filmeRepository.save(filme));
    }

    @Transactional
    public FilmeResponseDto atualizarFilme(FilmeRequestDto dto, Long id) {
        FilmeEntity filme = buscarEntidadePorId(id);

        filme.setTitulo(dto.titulo());
        filme.setGenero(dto.genero());
        filme.setAnoDeLancamento(dto.anoDeLancamento());
        filme.setNotaIMDB(dto.notaIMDB());

        return FilmeResponseDto.fromEntity(filmeRepository.save(filme));
    }

    @Transactional
    public FilmeResponseDto atualizarParcialmente(FilmePatchDto dto, Long id) {
        FilmeEntity filme = buscarEntidadePorId(id);

        if (dto.titulo() != null) {
            filme.setTitulo(dto.titulo());
        }
        if (dto.genero() != null) {
            filme.setGenero(dto.genero());
        }
        if (dto.anoDeLancamento() != null) {
            filme.setAnoDeLancamento(dto.anoDeLancamento());
        }
        if (dto.notaIMDB() != null) {
            filme.setNotaIMDB(dto.notaIMDB());
        }

        return FilmeResponseDto.fromEntity(filmeRepository.save(filme));
    }

    @Transactional
    public void deletarFilme(Long id) {
        FilmeEntity filme = buscarEntidadePorId(id);
        filmeRepository.delete(filme);
    }

    private FilmeEntity buscarEntidadePorId(Long id) {
        return filmeRepository.findById(id)
                .orElseThrow(() -> new FilmeNaoEncontradoException("Filme não encontrado com id: " + id));
    }
}