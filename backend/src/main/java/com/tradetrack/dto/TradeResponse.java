package com.tradetrack.dto;

import com.tradetrack.domain.TradeSide;

import java.math.BigDecimal;

public record TradeResponse(
        Long id,
        Long userId,
        String symbol,
        BigDecimal quantity,
        BigDecimal price,
        TradeSide side,
        String executedAt,
        String createdAt
) {}
