package com.tradetrack.exception;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public record ApiError(
        Instant timestamp,
        int status,
        String message,
        Map<String, List<String>> fieldErrors
) {
    public static ApiError of(int status, String message) {
        return new ApiError(Instant.now(), status, message, Map.of());
    }

    public static ApiError withFieldErrors(int status, String message, Map<String, List<String>> fieldErrors) {
        return new ApiError(Instant.now(), status, message, fieldErrors == null ? Map.of() : fieldErrors);
    }
}
