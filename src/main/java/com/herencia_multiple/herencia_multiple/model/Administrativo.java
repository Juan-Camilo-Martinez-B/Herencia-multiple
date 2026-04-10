package com.herencia_multiple.herencia_multiple.model;

public class Administrativo extends Persona implements Aprobador, Notificable, Autenticable {

    private String area;

    public Administrativo(String nombre, String correo, String area) {
        super(nombre, correo);
        setArea(area);
    }
    
    public String getArea() {
        return area;
    }
    
    public void setArea(String area) {
        if (area == null || area.isBlank()) {
            throw new IllegalArgumentException("El área es obligatoria");
        }
        this.area = area;
    }

    @Override
    public void aprobarSolicitud(String codigoSolicitud) {
        if (codigoSolicitud == null || codigoSolicitud.isBlank()) {
            throw new IllegalArgumentException("El código de solicitud es obligatorio");
        }
    }

    @Override
    public void enviarNotificacion(String mensaje) {
        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("El mensaje de notificación es obligatorio");
        }
    }

    @Override
    public void login(String usuario, String password) {
        if (usuario == null || usuario.isBlank() || password == null || password.isBlank()) {
            throw new IllegalArgumentException("Usuario y contraseña son obligatorios");
        }
    }

}
