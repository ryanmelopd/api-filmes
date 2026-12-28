package com.melo.api_filmes.controller;

import com.melo.api_filmes.dto.patch.FilmePatchDto;
import com.melo.api_filmes.dto.request.FilmeRequestDto;
import com.melo.api_filmes.dto.response.FilmeResponseDto;
import com.melo.api_filmes.service.FilmeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/filmes")
@RequiredArgsConstructor
public class FilmeController {
    private final FilmeService filmeService;

    @GetMapping
    public List<FilmeResponseDto> listarTodos() {
        return filmeService.listarTodos();
    }

    @GetMapping("/{id}")
    public FilmeResponseDto buscarPorId(@PathVariable Long id) {
        return filmeService.buscarFilmePorId(id);
    }

    @GetMapping("/melhores-avaliados")
    public List<FilmeResponseDto> listarFilmesMaisBemAvaliados() {
        return filmeService.listarFilmesMaisBemAvaliados();
    }

    @GetMapping("/melhor-avaliado")
    public FilmeResponseDto listarFilmeMelhorAvaliado() {
        return filmeService.listarFilmeMelhorAvaliado();
    }

    @GetMapping("/pior-avaliado")
    public FilmeResponseDto listarFilmePiorAvaliado() {
        return filmeService.listarFilmePiorAvaliado();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FilmeResponseDto criarFilme(@Valid @RequestBody FilmeRequestDto dto) {
        return filmeService.criarFilme(dto);
    }

    @PutMapping("/{id}")
    public FilmeResponseDto atualizarFilme(@PathVariable Long id, @Valid @RequestBody FilmeRequestDto dto) {
        return filmeService.atualizarFilme(dto, id);
    }

    @PatchMapping("/{id}")
    public FilmeResponseDto atualizarParcialmente(@PathVariable Long id, @Valid @RequestBody FilmePatchDto dto) {
        return filmeService.atualizarParcialmente(dto, id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarFilme(@PathVariable Long id) {
        filmeService.deletarFilme(id);
    }
}