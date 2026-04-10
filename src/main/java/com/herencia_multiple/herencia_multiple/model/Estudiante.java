package com.herencia_multiple.herencia_multiple.model;

public class Estudiante extends Persona implements Notificable, Autenticable {

    private String codigo;

    public Estudiante(String nombre, String correo, String codigo){
        super(nombre, correo);
        setCodigo(codigo);
    }
    
    public String getCodigo() {
        return codigo;
    }
    
    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código del estudiante es obligatorio");
        }
        this.codigo = codigo;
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
