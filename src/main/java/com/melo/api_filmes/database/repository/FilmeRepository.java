package com.melo.api_filmes.database.repository;

import com.melo.api_filmes.database.model.FilmeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FilmeRepository extends JpaRepository<FilmeEntity, Long> {

    List<FilmeEntity> findByNotaIMDBGreaterThanEqual(Double nota);

    Optional<FilmeEntity> findFirstByNotaIMDBIsNotNullOrderByNotaIMDBDesc();

    Optional<FilmeEntity> findFirstByNotaIMDBIsNotNullOrderByNotaIMDBAsc();

    Optional<FilmeEntity> findById(Long id);
}