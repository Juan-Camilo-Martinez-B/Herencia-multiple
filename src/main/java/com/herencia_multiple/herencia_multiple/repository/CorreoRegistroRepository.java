package com.herencia_multiple.herencia_multiple.repository;

public interface CorreoRegistroRepository {
    void guardarCorreo(String destino, String asunto, String mensaje, boolean simulado);
}
