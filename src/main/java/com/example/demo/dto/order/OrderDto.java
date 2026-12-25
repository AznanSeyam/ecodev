package com.example.demo.dto.order;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderDto(
    Integer id,
    String gameTitle,
    BigDecimal amountPaid,
    Instant purchaseDate,
    String status
) {}