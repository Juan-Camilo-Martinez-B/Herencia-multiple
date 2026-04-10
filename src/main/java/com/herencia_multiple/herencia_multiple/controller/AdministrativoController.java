package com.herencia_multiple.herencia_multiple.controller;

import com.herencia_multiple.herencia_multiple.dto.AdministrativoLoginRequestDto;
import com.herencia_multiple.herencia_multiple.dto.AdministrativoNotificacionRequestDto;
import com.herencia_multiple.herencia_multiple.dto.ApiResponseDto;
import com.herencia_multiple.herencia_multiple.dto.AprobacionRequestDto;
import com.herencia_multiple.herencia_multiple.service.AdministrativoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/administrativos")
public class AdministrativoController {

    private final AdministrativoService administrativoService;

    public AdministrativoController(AdministrativoService administrativoService) {
        this.administrativoService = administrativoService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponseDto> login(@RequestBody AdministrativoLoginRequestDto request) {
        return ResponseEntity.ok(administrativoService.login(request));
    }

    @PostMapping("/aprobaciones")
    public ResponseEntity<ApiResponseDto> aprobarSolicitud(@RequestBody AprobacionRequestDto request) {
        return ResponseEntity.ok(administrativoService.aprobarSolicitud(request));
    }

    @PostMapping("/notificaciones")
    public ResponseEntity<ApiResponseDto> enviarNotificacion(@RequestBody AdministrativoNotificacionRequestDto request) {
        return ResponseEntity.ok(administrativoService.enviarNotificacion(request));
    }
}
