package com.tradetrack.dto;

import com.tradetrack.domain.TradeSide;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.Instant;

public record TradeUpdateRequest(
        Long userId,
        @NotBlank @Size(max = 32) String symbol,
        @NotNull @Positive BigDecimal quantity,
        @NotNull @Positive BigDecimal price,
        @NotNull TradeSide side,
        @NotNull Instant executedAt
) {}
