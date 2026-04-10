package com.herencia_multiple.herencia_multiple.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PostgresCorreoRegistroRepository implements CorreoRegistroRepository {

    private final JdbcTemplate jdbcTemplate;

    public PostgresCorreoRegistroRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void guardarCorreo(String destino, String asunto, String mensaje, boolean simulado) {
        jdbcTemplate.update("""
                INSERT INTO correo_registro
                (destino, asunto, mensaje, simulado, fecha)
                VALUES (?, ?, ?, ?, CURRENT_TIMESTAMP)
                """, destino, asunto, mensaje, simulado);
    }
}
