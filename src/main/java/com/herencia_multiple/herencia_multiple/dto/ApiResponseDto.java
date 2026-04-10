package com.herencia_multiple.herencia_multiple.dto;

import java.time.LocalDateTime;

public record ApiResponseDto(
        String operacion,
        String mensaje,
        LocalDateTime fecha
) {
}
