package com.herencia_multiple.herencia_multiple.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.herencia_multiple.herencia_multiple.model.Estudiante;

@Repository
public class PostgresEstudianteOperacionRepository implements EstudianteOperacionRepository {

    private final JdbcTemplate jdbcTemplate;

    public PostgresEstudianteOperacionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void guardarLogin(Estudiante estudiante, String usuario) {
        jdbcTemplate.update("""
                INSERT INTO estudiante_operaciones
                (nombre, correo, codigo, tipo_operacion, usuario, fecha)
                VALUES (?, ?, ?, ?, ?, CURRENT_TIMESTAMP)
                """, estudiante.getNombre(), estudiante.getCorreo(), estudiante.getCodigo(), "LOGIN", usuario);
    }

    @Override
    public void guardarNotificacion(Estudiante estudiante, String correoDestino, String asunto, String mensaje) {
        jdbcTemplate.update("""
                INSERT INTO estudiante_operaciones
                (nombre, correo, codigo, tipo_operacion, correo_destino, asunto, mensaje, fecha)
                VALUES (?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)
                """, estudiante.getNombre(), estudiante.getCorreo(), estudiante.getCodigo(), "NOTIFICACION", correoDestino, asunto, mensaje);
    }
}
