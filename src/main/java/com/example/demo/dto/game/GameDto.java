package com.example.demo.dto.game;


public record GameDto(
    Integer id,
    String title,
    String description,
    Double price,
    String coverImageUrl,
    String genreName
) {}
