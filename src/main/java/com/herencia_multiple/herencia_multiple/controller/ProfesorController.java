package com.herencia_multiple.herencia_multiple.controller;

import com.herencia_multiple.herencia_multiple.dto.ApiResponseDto;
import com.herencia_multiple.herencia_multiple.dto.EvaluacionRequestDto;
import com.herencia_multiple.herencia_multiple.dto.ProfesorLoginRequestDto;
import com.herencia_multiple.herencia_multiple.dto.ProfesorNotificacionRequestDto;
import com.herencia_multiple.herencia_multiple.service.ProfesorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/profesores")
public class ProfesorController {

    private final ProfesorService profesorService;

    public ProfesorController(ProfesorService profesorService) {
        this.profesorService = profesorService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponseDto> login(@RequestBody ProfesorLoginRequestDto request) {
        return ResponseEntity.ok(profesorService.login(request));
    }

    @PostMapping("/notificaciones")
    public ResponseEntity<ApiResponseDto> enviarNotificacion(@RequestBody ProfesorNotificacionRequestDto request) {
        return ResponseEntity.ok(profesorService.enviarNotificacion(request));
    }

    @PostMapping("/evaluaciones")
    public ResponseEntity<ApiResponseDto> evaluar(@RequestBody EvaluacionRequestDto request) {
        return ResponseEntity.ok(profesorService.evaluar(request));
    }
}
