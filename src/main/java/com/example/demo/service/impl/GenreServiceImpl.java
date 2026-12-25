package com.example.demo.service.impl;

import com.example.demo.dto.genre.CreateGenreDto;
import com.example.demo.dto.genre.GenreDto;
import com.example.demo.dto.genre.UpdateGenreDto;
import com.example.demo.entity.Genre;
import com.example.demo.repository.GenreRepository;
import com.example.demo.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;

    private GenreDto toDto(Genre genre) {
        return new GenreDto(genre.getId(), genre.getName());
    }

    @Override
    public List<GenreDto> getAll() {
        return genreRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public Optional<GenreDto> getById(Integer id) {
        return genreRepository.findById(id).map(this::toDto);
    }

    @Override
    public GenreDto create(CreateGenreDto dto) {
        Genre genre = Genre.builder()
                .name(dto.name())
                .build();
        return toDto(genreRepository.save(genre));
    }

    @Override
    public boolean update(Integer id, UpdateGenreDto dto) {
        Optional<Genre> optionalGenre = genreRepository.findById(id);
        if (optionalGenre.isEmpty()) return false;

        Genre genre = optionalGenre.get();
        genre.setName(dto.name());
        genreRepository.save(genre);
        return true;
    }

    @Override
    public boolean delete(Integer id) {
        if (!genreRepository.existsById(id)) return false;
        genreRepository.deleteById(id);
        return true;
    }
}