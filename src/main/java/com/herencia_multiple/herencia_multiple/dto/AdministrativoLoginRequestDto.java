package com.herencia_multiple.herencia_multiple.dto;

public record AdministrativoLoginRequestDto(
        String nombre,
        String correo,
        String area,
        String usuario,
        String password
) {
}
