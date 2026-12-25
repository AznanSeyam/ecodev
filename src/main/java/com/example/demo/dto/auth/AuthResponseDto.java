package com.example.demo.dto.auth;

import java.math.BigDecimal;

public record AuthResponseDto(
        String username,
        String email,
        String token,
        String role,
        BigDecimal walletBalance
) {
}