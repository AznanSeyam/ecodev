package com.example.demo.controller;

import com.example.demo.dto.game.CreateGameDto;
import com.example.demo.dto.game.GameDto;
import com.example.demo.dto.game.UpdateGameDto;
import com.example.demo.service.GameService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;

    @GetMapping
    public ResponseEntity<List<GameDto>> getAll() {
        return ResponseEntity.ok(gameService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        return gameService.getById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(404).body("Game with Id " + id + " not found."));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<GameDto> create(@Valid @RequestBody CreateGameDto dto) {
        GameDto created = gameService.create(dto);
        return ResponseEntity.created(URI.create("/api/games/" + created.id())).body(created);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> update(@PathVariable Integer id, @Valid @RequestBody UpdateGameDto dto) {
        boolean isUpdated = gameService.update(id, dto);
        if (!isUpdated) {
            return ResponseEntity.status(404).body("Game with Id " + id + " not found.");
        }
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        boolean isDeleted = gameService.delete(id);
        if (!isDeleted) {
            return ResponseEntity.status(404).body("Game with Id " + id + " not found.");
        }
        return ResponseEntity.noContent().build();
    }
}
