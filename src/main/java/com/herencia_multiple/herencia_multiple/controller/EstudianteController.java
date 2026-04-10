package com.herencia_multiple.herencia_multiple.controller;

import com.herencia_multiple.herencia_multiple.dto.ApiResponseDto;
import com.herencia_multiple.herencia_multiple.dto.EstudianteLoginRequestDto;
import com.herencia_multiple.herencia_multiple.dto.EstudianteNotificacionRequestDto;
import com.herencia_multiple.herencia_multiple.service.EstudianteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponseDto> login(@RequestBody EstudianteLoginRequestDto request) {
        return ResponseEntity.ok(estudianteService.login(request));
    }

    @PostMapping("/notificaciones")
    public ResponseEntity<ApiResponseDto> enviarNotificacion(@RequestBody EstudianteNotificacionRequestDto request) {
        return ResponseEntity.ok(estudianteService.enviarNotificacion(request));
    }
}
