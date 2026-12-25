package com.example.demo.dto.game;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateGameDto(
    @NotBlank String title,
    String description,
    @NotNull @PositiveOrZero Double price,
    String coverImageUrl,
    String downloadUrl,
    @NotNull Integer genreId
) {}