package com.herencia_multiple.herencia_multiple.dto;

public record ProfesorLoginRequestDto(
        String nombre,
        String correo,
        String especialidad,
        String usuario,
        String password
) {
}
