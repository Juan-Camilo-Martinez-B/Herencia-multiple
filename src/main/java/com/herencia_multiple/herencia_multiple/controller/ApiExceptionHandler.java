package com.herencia_multiple.herencia_multiple.controller;

import java.time.LocalDateTime;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.herencia_multiple.herencia_multiple.dto.ApiResponseDto;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponseDto> handleValidation(IllegalArgumentException ex) {
        ApiResponseDto response = new ApiResponseDto("VALIDACION", ex.getMessage(), LocalDateTime.now());
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler({MailException.class, DataAccessException.class})
    public ResponseEntity<ApiResponseDto> handleInfra(Exception ex) {
        String detalle = obtenerMensajeRaiz(ex);
        ApiResponseDto response = new ApiResponseDto("INFRAESTRUCTURA", detalle, LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }

    private String obtenerMensajeRaiz(Throwable throwable) {
        Throwable actual = throwable;
        while (actual.getCause() != null) {
            actual = actual.getCause();
        }
        return actual.getMessage() != null ? actual.getMessage() : throwable.getMessage();
    }
}
