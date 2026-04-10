package com.herencia_multiple.herencia_multiple.service;

import com.herencia_multiple.herencia_multiple.dto.ApiResponseDto;
import com.herencia_multiple.herencia_multiple.dto.EstudianteLoginRequestDto;
import com.herencia_multiple.herencia_multiple.dto.EstudianteNotificacionRequestDto;
import com.herencia_multiple.herencia_multiple.model.Estudiante;
import com.herencia_multiple.herencia_multiple.repository.EstudianteOperacionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EstudianteService {

    private final CorreoService correoService;
    private final EstudianteOperacionRepository estudianteOperacionRepository;

    public EstudianteService(
            CorreoService correoService,
            EstudianteOperacionRepository estudianteOperacionRepository
    ) {
        this.correoService = correoService;
        this.estudianteOperacionRepository = estudianteOperacionRepository;
    }

    public ApiResponseDto login(EstudianteLoginRequestDto request) {
        Estudiante estudiante = new Estudiante(request.nombre(), request.correo(), request.codigo());
        estudiante.login(request.usuario(), request.password());
        estudianteOperacionRepository.guardarLogin(estudiante, request.usuario());
        return new ApiResponseDto("LOGIN_ESTUDIANTE", "Inicio de sesión exitoso", LocalDateTime.now());
    }

    public ApiResponseDto enviarNotificacion(EstudianteNotificacionRequestDto request) {
        Estudiante estudiante = new Estudiante(request.nombre(), request.correo(), request.codigo());
        estudiante.enviarNotificacion(request.mensaje());
        correoService.enviarCorreo(request.correoDestino(), request.asunto(), request.mensaje());
        estudianteOperacionRepository.guardarNotificacion(
                estudiante,
                request.correoDestino(),
                request.asunto(),
                request.mensaje()
        );
        return new ApiResponseDto("NOTIFICACION_ESTUDIANTE", "Notificación enviada", LocalDateTime.now());
    }
}
