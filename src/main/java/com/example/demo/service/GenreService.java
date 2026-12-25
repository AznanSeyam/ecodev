package com.example.demo.service;

import com.example.demo.dto.genre.CreateGenreDto;
import com.example.demo.dto.genre.GenreDto;
import com.example.demo.dto.genre.UpdateGenreDto;
import java.util.List;
import java.util.Optional;

public interface GenreService {
    List<GenreDto> getAll();
    Optional<GenreDto> getById(Integer id);
    GenreDto create(CreateGenreDto dto);
    boolean update(Integer id, UpdateGenreDto dto);
    boolean delete(Integer id);
}