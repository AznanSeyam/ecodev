package com.example.demo.dto.genre;

import jakarta.validation.constraints.NotBlank;

public record UpdateGenreDto(
    @NotBlank String name
) {}