package com.herencia_multiple.herencia_multiple.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.herencia_multiple.herencia_multiple.model.Profesor;

@Repository
public class PostgresProfesorOperacionRepository implements ProfesorOperacionRepository {

    private final JdbcTemplate jdbcTemplate;

    public PostgresProfesorOperacionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void guardarLogin(Profesor profesor, String usuario) {
        jdbcTemplate.update("""
                INSERT INTO profesor_operaciones
                (nombre, correo, especialidad, tipo_operacion, usuario, fecha)
                VALUES (?, ?, ?, ?, ?, CURRENT_TIMESTAMP)
                """, profesor.getNombre(), profesor.getCorreo(), profesor.getEspecialidad(), "LOGIN", usuario);
    }

    @Override
    public void guardarNotificacion(Profesor profesor, String correoDestino, String asunto, String mensaje) {
        jdbcTemplate.update("""
                INSERT INTO profesor_operaciones
                (nombre, correo, especialidad, tipo_operacion, correo_destino, asunto, mensaje, fecha)
                VALUES (?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)
                """, profesor.getNombre(), profesor.getCorreo(), profesor.getEspecialidad(), "NOTIFICACION", correoDestino, asunto, mensaje);
    }

    @Override
    public void guardarEvaluacion(
            Profesor profesor,
            String estudianteNombre,
            String estudianteCorreo,
            String codigoEstudiante,
            double nota
    ) {
        jdbcTemplate.update("""
                INSERT INTO profesor_operaciones
                (nombre, correo, especialidad, tipo_operacion, estudiante_nombre, estudiante_correo, codigo_estudiante, nota, fecha)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)
                """, profesor.getNombre(), profesor.getCorreo(), profesor.getEspecialidad(), "EVALUACION", estudianteNombre, estudianteCorreo, codigoEstudiante, nota);
    }
}
