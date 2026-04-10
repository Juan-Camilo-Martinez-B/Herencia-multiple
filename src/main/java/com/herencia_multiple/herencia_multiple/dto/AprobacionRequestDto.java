package com.herencia_multiple.herencia_multiple.dto;

public record AprobacionRequestDto(
        String nombre,
        String correo,
        String area,
        String codigoSolicitud,
        String correoDestino
) {
}
