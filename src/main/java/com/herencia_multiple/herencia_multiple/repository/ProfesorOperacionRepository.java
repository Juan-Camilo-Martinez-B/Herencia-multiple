package com.herencia_multiple.herencia_multiple.repository;

import com.herencia_multiple.herencia_multiple.model.Profesor;

public interface ProfesorOperacionRepository {
    void guardarLogin(Profesor profesor, String usuario);
    void guardarNotificacion(Profesor profesor, String correoDestino, String asunto, String mensaje);
    void guardarEvaluacion(
            Profesor profesor,
            String estudianteNombre,
            String estudianteCorreo,
            String codigoEstudiante,
            double nota
    );
}
