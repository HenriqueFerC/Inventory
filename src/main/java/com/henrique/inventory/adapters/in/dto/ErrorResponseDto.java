package com.henrique.inventory.adapters.in.dto;

import java.time.LocalDateTime;

public record ErrorResponseDto(
    String message,
    int status,
    String path,
    LocalDateTime timestamp
) {
}
