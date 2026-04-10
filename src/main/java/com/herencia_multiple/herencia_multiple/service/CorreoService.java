package com.herencia_multiple.herencia_multiple.service;

import com.herencia_multiple.herencia_multiple.repository.CorreoRegistroRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class CorreoService {

    private final CorreoRegistroRepository correoRegistroRepository;
    private final boolean simulacionBloqueada;

    public CorreoService(
            CorreoRegistroRepository correoRegistroRepository,
            @Value("${app.mail.locked-simulation:true}") boolean simulacionBloqueada
    ) {
        this.correoRegistroRepository = correoRegistroRepository;
        this.simulacionBloqueada = simulacionBloqueada;
    }

    public void enviarCorreo(String destino, String asunto, String mensaje) {
        if (destino == null || destino.isBlank() || !destino.contains("@")) {
            throw new IllegalArgumentException("El correo destino es inválido");
        }
        if (asunto == null || asunto.isBlank()) {
            throw new IllegalArgumentException("El asunto es obligatorio");
        }
        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("El mensaje es obligatorio");
        }

        correoRegistroRepository.guardarCorreo(destino, asunto, mensaje, simulacionBloqueada);
    }
}
