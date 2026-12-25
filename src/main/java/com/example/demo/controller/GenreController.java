package com.example.demo.controller;

import com.example.demo.dto.genre.CreateGenreDto;
import com.example.demo.dto.genre.GenreDto;
import com.example.demo.dto.genre.UpdateGenreDto;
import com.example.demo.service.GenreService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/genres")
@RequiredArgsConstructor
public class GenreController {

    private final GenreService genreService;

    @GetMapping
    public ResponseEntity<List<GenreDto>> getAll() {
        return ResponseEntity.ok(genreService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        return genreService.getById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(404).body("Genre with Id " + id + " not found."));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<GenreDto> create(@Valid @RequestBody CreateGenreDto dto) {
        GenreDto created = genreService.create(dto);
        return ResponseEntity.created(URI.create("/api/genres/" + created.id())).body(created);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> update(@PathVariable Integer id, @Valid @RequestBody UpdateGenreDto dto) {
        boolean isUpdated = genreService.update(id, dto);
        if (!isUpdated) {
            return ResponseEntity.status(404).body("Genre with Id " + id + " not found.");
        }
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        boolean isDeleted = genreService.delete(id);
        if (!isDeleted) {
            return ResponseEntity.status(404).body("Genre with Id " + id + " not found.");
        }
        return ResponseEntity.noContent().build();
    }
}