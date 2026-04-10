package com.herencia_multiple.herencia_multiple.service;

import com.herencia_multiple.herencia_multiple.dto.ApiResponseDto;
import com.herencia_multiple.herencia_multiple.dto.EvaluacionRequestDto;
import com.herencia_multiple.herencia_multiple.dto.ProfesorLoginRequestDto;
import com.herencia_multiple.herencia_multiple.dto.ProfesorNotificacionRequestDto;
import com.herencia_multiple.herencia_multiple.model.Estudiante;
import com.herencia_multiple.herencia_multiple.model.Profesor;
import com.herencia_multiple.herencia_multiple.repository.ProfesorOperacionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ProfesorService {

    private final CorreoService correoService;
    private final ProfesorOperacionRepository profesorOperacionRepository;

    public ProfesorService(
            CorreoService correoService,
            ProfesorOperacionRepository profesorOperacionRepository
    ) {
        this.correoService = correoService;
        this.profesorOperacionRepository = profesorOperacionRepository;
    }

    public ApiResponseDto login(ProfesorLoginRequestDto request) {
        Profesor profesor = new Profesor(request.nombre(), request.correo(), request.especialidad());
        profesor.login(request.usuario(), request.password());
        profesorOperacionRepository.guardarLogin(profesor, request.usuario());
        return new ApiResponseDto("LOGIN_PROFESOR", "Inicio de sesión exitoso", LocalDateTime.now());
    }

    public ApiResponseDto enviarNotificacion(ProfesorNotificacionRequestDto request) {
        Profesor profesor = new Profesor(request.nombre(), request.correo(), request.especialidad());
        profesor.enviarNotificacion(request.mensaje());
        correoService.enviarCorreo(request.correoDestino(), request.asunto(), request.mensaje());
        profesorOperacionRepository.guardarNotificacion(
                profesor,
                request.correoDestino(),
                request.asunto(),
                request.mensaje()
        );
        return new ApiResponseDto("NOTIFICACION_PROFESOR", "Notificación enviada", LocalDateTime.now());
    }

    public ApiResponseDto evaluar(EvaluacionRequestDto request) {
        Profesor profesor = new Profesor(request.profesorNombre(), request.profesorCorreo(), request.especialidad());
        Estudiante estudiante = new Estudiante(request.estudianteNombre(), request.estudianteCorreo(), request.codigoEstudiante());
        profesor.evaluar(estudiante, request.nota());
        String mensaje = "Se registró la nota " + request.nota() + " para " + estudiante.getNombre();
        correoService.enviarCorreo(estudiante.getCorreo(), "Resultado de evaluación", mensaje);
        profesorOperacionRepository.guardarEvaluacion(
                profesor,
                estudiante.getNombre(),
                estudiante.getCorreo(),
                estudiante.getCodigo(),
                request.nota()
        );
        return new ApiResponseDto("EVALUACION", mensaje, LocalDateTime.now());
    }
}
