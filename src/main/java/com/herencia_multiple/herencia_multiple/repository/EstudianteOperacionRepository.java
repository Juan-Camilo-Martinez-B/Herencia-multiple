package com.herencia_multiple.herencia_multiple.repository;

import com.herencia_multiple.herencia_multiple.model.Estudiante;

public interface EstudianteOperacionRepository {
    void guardarLogin(Estudiante estudiante, String usuario);
    void guardarNotificacion(Estudiante estudiante, String correoDestino, String asunto, String mensaje);
}
