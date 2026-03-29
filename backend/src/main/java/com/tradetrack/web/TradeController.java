package com.tradetrack.web;

import com.tradetrack.dto.TradeCreateRequest;
import com.tradetrack.dto.TradeResponse;
import com.tradetrack.dto.TradeUpdateRequest;
import com.tradetrack.service.TradeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/trades")
@RequiredArgsConstructor
@Tag(name = "Trades", description = "Trade CRUD (Part A - unsecured)")
public class TradeController {

    private final TradeService tradeService;

    @GetMapping
    @Operation(summary = "List all trades")
    public List<TradeResponse> list() {
        return tradeService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get trade by id")
    public TradeResponse get(@PathVariable Long id) {
        return tradeService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Create trade")
    public ResponseEntity<TradeResponse> create(@Valid @RequestBody TradeCreateRequest request) {
        TradeResponse body = tradeService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update trade")
    public TradeResponse update(@PathVariable Long id, @Valid @RequestBody TradeUpdateRequest request) {
        return tradeService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete trade")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        tradeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
