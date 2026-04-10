package com.herencia_multiple.herencia_multiple.dto;

public record AdministrativoNotificacionRequestDto(
        String nombre,
        String correo,
        String area,
        String correoDestino,
        String asunto,
        String mensaje
) {
}
