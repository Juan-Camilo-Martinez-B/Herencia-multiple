package com.herencia_multiple.herencia_multiple.dto;

public record EstudianteNotificacionRequestDto(
        String nombre,
        String correo,
        String codigo,
        String correoDestino,
        String asunto,
        String mensaje
) {
}
