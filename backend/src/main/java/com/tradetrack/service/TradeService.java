package com.tradetrack.service;

import com.tradetrack.domain.Trade;
import com.tradetrack.domain.TradeSide;
import com.tradetrack.domain.User;
import com.tradetrack.dto.TradeCreateRequest;
import com.tradetrack.dto.TradeResponse;
import com.tradetrack.dto.TradeUpdateRequest;
import com.tradetrack.exception.ResourceNotFoundException;
import com.tradetrack.repository.TradeRepository;
import com.tradetrack.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TradeService {

    private static final DateTimeFormatter ISO = DateTimeFormatter.ISO_INSTANT;

    private final TradeRepository tradeRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<TradeResponse> findAll() {
        return tradeRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public TradeResponse findById(Long id) {
        return toResponse(getTrade(id));
    }

    @Transactional
    public TradeResponse create(TradeCreateRequest request) {
        User user = null;
        if (request.userId() != null) {
            user = userRepository.findById(request.userId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found: " + request.userId()));
        }
        Instant executed = request.executedAt() != null ? request.executedAt() : Instant.now();
        Trade trade = Trade.builder()
                .user(user)
                .symbol(request.symbol().trim().toUpperCase())
                .quantity(request.quantity())
                .price(request.price())
                .side(request.side())
                .executedAt(executed)
                .createdAt(Instant.now())
                .build();
        return toResponse(tradeRepository.save(trade));
    }

    @Transactional
    public TradeResponse update(Long id, TradeUpdateRequest request) {
        Trade trade = getTrade(id);
        User user = null;
        if (request.userId() != null) {
            user = userRepository.findById(request.userId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found: " + request.userId()));
        }
        trade.setUser(user);
        trade.setSymbol(request.symbol().trim().toUpperCase());
        trade.setQuantity(request.quantity());
        trade.setPrice(request.price());
        trade.setSide(request.side());
        trade.setExecutedAt(request.executedAt());
        return toResponse(tradeRepository.save(trade));
    }

    @Transactional
    public void delete(Long id) {
        if (!tradeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Trade not found: " + id);
        }
        tradeRepository.deleteById(id);
    }

    private Trade getTrade(Long id) {
        return tradeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Trade not found: " + id));
    }

    private TradeResponse toResponse(Trade trade) {
        Long userId = trade.getUser() != null ? trade.getUser().getId() : null;
        return new TradeResponse(
                trade.getId(),
                userId,
                trade.getSymbol(),
                trade.getQuantity(),
                trade.getPrice(),
                trade.getSide(),
                ISO.format(trade.getExecutedAt()),
                ISO.format(trade.getCreatedAt())
        );
    }
}
