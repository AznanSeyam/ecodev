package com.example.demo.service;

import com.example.demo.dto.game.CreateGameDto;
import com.example.demo.dto.game.GameDto;
import com.example.demo.dto.game.UpdateGameDto;
import java.util.List;
import java.util.Optional;

public interface GameService {
    List<GameDto> getAll();
    Optional<GameDto> getById(Integer id);
    GameDto create(CreateGameDto dto);
    boolean update(Integer id, UpdateGameDto dto);
    boolean delete(Integer id);
}