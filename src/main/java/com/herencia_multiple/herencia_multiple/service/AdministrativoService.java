package com.herencia_multiple.herencia_multiple.service;

import com.herencia_multiple.herencia_multiple.dto.AdministrativoLoginRequestDto;
import com.herencia_multiple.herencia_multiple.dto.AdministrativoNotificacionRequestDto;
import com.herencia_multiple.herencia_multiple.dto.ApiResponseDto;
import com.herencia_multiple.herencia_multiple.dto.AprobacionRequestDto;
import com.herencia_multiple.herencia_multiple.model.Administrativo;
import com.herencia_multiple.herencia_multiple.repository.AdministrativoOperacionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AdministrativoService {

    private final CorreoService correoService;
    private final AdministrativoOperacionRepository administrativoOperacionRepository;

    public AdministrativoService(
            CorreoService correoService,
            AdministrativoOperacionRepository administrativoOperacionRepository
    ) {
        this.correoService = correoService;
        this.administrativoOperacionRepository = administrativoOperacionRepository;
    }

    public ApiResponseDto login(AdministrativoLoginRequestDto request) {
        Administrativo administrativo = new Administrativo(request.nombre(), request.correo(), request.area());
        administrativo.login(request.usuario(), request.password());
        administrativoOperacionRepository.guardarLogin(administrativo, request.usuario());
        return new ApiResponseDto("LOGIN_ADMINISTRATIVO", "Inicio de sesión exitoso", LocalDateTime.now());
    }

    public ApiResponseDto aprobarSolicitud(AprobacionRequestDto request) {
        Administrativo administrativo = new Administrativo(request.nombre(), request.correo(), request.area());
        administrativo.aprobarSolicitud(request.codigoSolicitud());
        String mensaje = "La solicitud " + request.codigoSolicitud() + " fue aprobada por " + administrativo.getNombre();
        correoService.enviarCorreo(request.correoDestino(), "Solicitud aprobada", mensaje);
        administrativoOperacionRepository.guardarAprobacion(
                administrativo,
                request.codigoSolicitud(),
                request.correoDestino()
        );
        return new ApiResponseDto("APROBACION", mensaje, LocalDateTime.now());
    }

    public ApiResponseDto enviarNotificacion(AdministrativoNotificacionRequestDto request) {
        Administrativo administrativo = new Administrativo(request.nombre(), request.correo(), request.area());
        administrativo.enviarNotificacion(request.mensaje());
        correoService.enviarCorreo(request.correoDestino(), request.asunto(), request.mensaje());
        administrativoOperacionRepository.guardarNotificacion(
                administrativo,
                request.correoDestino(),
                request.asunto(),
                request.mensaje()
        );
        return new ApiResponseDto("NOTIFICACION_ADMINISTRATIVO", "Notificación enviada", LocalDateTime.now());
    }
}
