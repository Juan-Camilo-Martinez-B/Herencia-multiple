package com.herencia_multiple.herencia_multiple.dto;

public record ProfesorNotificacionRequestDto(
        String nombre,
        String correo,
        String especialidad,
        String correoDestino,
        String asunto,
        String mensaje
) {
}
