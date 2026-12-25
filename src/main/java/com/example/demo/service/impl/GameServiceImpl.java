package com.example.demo.service.impl;

import com.example.demo.dto.game.CreateGameDto;
import com.example.demo.dto.game.GameDto;
import com.example.demo.dto.game.UpdateGameDto;
import com.example.demo.entity.Game;
import com.example.demo.entity.Genre;
import com.example.demo.repository.GameRepository;
import com.example.demo.repository.GenreRepository;
import com.example.demo.service.GameService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GameServiceImpl implements GameService {

    private final GameRepository gameRepository;
    private final GenreRepository genreRepository;

    private GameDto toDto(Game game) {
        return new GameDto(
                game.getId(),
                game.getTitle(),
                game.getDescription(),
                game.getPrice(),
                game.getCoverImageUrl(),
                game.getGenre() != null ? game.getGenre().getName() : ""
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<GameDto> getAll() {
        return gameRepository.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<GameDto> getById(Integer id) {
        return gameRepository.findById(id).map(this::toDto);
    }

    @Override
    @Transactional
    public GameDto create(CreateGameDto dto) {
        Genre genre = genreRepository.findById(dto.genreId())
                .orElseThrow(() -> new IllegalArgumentException("Genre not found with id: " + dto.genreId()));

        Game game = Game.builder()
                .title(dto.title())
                .description(dto.description() != null ? dto.description() : "")
                .price(dto.price())
                .coverImageUrl(dto.coverImageUrl() != null ? dto.coverImageUrl() : "")
                .downloadUrl(dto.downloadUrl() != null ? dto.downloadUrl() : "")
                .genre(genre)
                .build();

        return toDto(gameRepository.save(game));
    }

    @Override
    @Transactional
    public boolean update(Integer id, UpdateGameDto dto) {
        Optional<Game> optionalGame = gameRepository.findById(id);
        if (optionalGame.isEmpty()) return false;

        Genre genre = genreRepository.findById(dto.genreId())
                .orElseThrow(() -> new IllegalArgumentException("Genre not found with id: " + dto.genreId()));

        Game game = optionalGame.get();
        game.setTitle(dto.title());
        game.setDescription(dto.description() != null ? dto.description() : "");
        game.setPrice(dto.price());
        game.setCoverImageUrl(dto.coverImageUrl() != null ? dto.coverImageUrl() : "");
        game.setGenre(genre);

        gameRepository.save(game);
        return true;
    }

    @Override
    @Transactional
    public boolean delete(Integer id) {
        if (!gameRepository.existsById(id)) return false;
        gameRepository.deleteById(id);
        return true;
    }
}