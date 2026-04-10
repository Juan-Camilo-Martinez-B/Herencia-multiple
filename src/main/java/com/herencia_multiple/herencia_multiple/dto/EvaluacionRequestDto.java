package com.herencia_multiple.herencia_multiple.dto;

public record EvaluacionRequestDto(
        String profesorNombre,
        String profesorCorreo,
        String especialidad,
        String estudianteNombre,
        String estudianteCorreo,
        String codigoEstudiante,
        double nota
) {
}
