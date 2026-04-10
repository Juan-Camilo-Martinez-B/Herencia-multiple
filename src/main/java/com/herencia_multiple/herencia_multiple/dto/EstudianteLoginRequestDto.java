package com.herencia_multiple.herencia_multiple.dto;

public record EstudianteLoginRequestDto(
        String nombre,
        String correo,
        String codigo,
        String usuario,
        String password
) {
}
