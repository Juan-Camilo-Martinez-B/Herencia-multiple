package com.herencia_multiple.herencia_multiple.model;

public class Profesor extends Persona implements Evaluador, Autenticable, Notificable {

    private String especialidad;

    public Profesor(String nombre, String correo, String especialidad) {
        super(nombre, correo);
        setEspecialidad(especialidad);
    }
    
    public String getEspecialidad() {
        return especialidad;
    }
    
    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.isBlank()) {
            throw new IllegalArgumentException("La especialidad es obligatoria");
        }
        this.especialidad = especialidad;
    }

    @Override
    public void evaluar(Estudiante estudiante, double nota) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante es obligatorio");
        }
        if (nota < 0 || nota > 5) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 5");
        }
    }

    @Override
    public void login(String usuario, String password) {
        if (usuario == null || usuario.isBlank() || password == null || password.isBlank()) {
            throw new IllegalArgumentException("Usuario y contraseña son obligatorios");
        }
    }

    @Override
    public void enviarNotificacion(String mensaje) {
        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("El mensaje de notificación es obligatorio");
        }
    }

}
