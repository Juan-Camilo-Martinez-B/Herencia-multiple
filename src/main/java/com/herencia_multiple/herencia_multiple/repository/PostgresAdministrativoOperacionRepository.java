package com.herencia_multiple.herencia_multiple.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.herencia_multiple.herencia_multiple.model.Administrativo;

@Repository
public class PostgresAdministrativoOperacionRepository implements AdministrativoOperacionRepository {

    private final JdbcTemplate jdbcTemplate;

    public PostgresAdministrativoOperacionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void guardarLogin(Administrativo administrativo, String usuario) {
        jdbcTemplate.update("""
                INSERT INTO administrativo_operaciones
                (nombre, correo, area, tipo_operacion, usuario, fecha)
                VALUES (?, ?, ?, ?, ?, CURRENT_TIMESTAMP)
                """, administrativo.getNombre(), administrativo.getCorreo(), administrativo.getArea(), "LOGIN", usuario);
    }

    @Override
    public void guardarAprobacion(Administrativo administrativo, String codigoSolicitud, String correoDestino) {
        jdbcTemplate.update("""
                INSERT INTO administrativo_operaciones
                (nombre, correo, area, tipo_operacion, codigo_solicitud, correo_destino, fecha)
                VALUES (?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)
                """, administrativo.getNombre(), administrativo.getCorreo(), administrativo.getArea(), "APROBACION", codigoSolicitud, correoDestino);
    }

    @Override
    public void guardarNotificacion(Administrativo administrativo, String correoDestino, String asunto, String mensaje) {
        jdbcTemplate.update("""
                INSERT INTO administrativo_operaciones
                (nombre, correo, area, tipo_operacion, correo_destino, asunto, mensaje, fecha)
                VALUES (?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)
                """, administrativo.getNombre(), administrativo.getCorreo(), administrativo.getArea(), "NOTIFICACION", correoDestino, asunto, mensaje);
    }
}
