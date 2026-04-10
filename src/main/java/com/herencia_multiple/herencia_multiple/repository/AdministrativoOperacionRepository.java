package com.herencia_multiple.herencia_multiple.repository;

import com.herencia_multiple.herencia_multiple.model.Administrativo;

public interface AdministrativoOperacionRepository {
    void guardarLogin(Administrativo administrativo, String usuario);
    void guardarAprobacion(Administrativo administrativo, String codigoSolicitud, String correoDestino);
    void guardarNotificacion(Administrativo administrativo, String correoDestino, String asunto, String mensaje);
}
