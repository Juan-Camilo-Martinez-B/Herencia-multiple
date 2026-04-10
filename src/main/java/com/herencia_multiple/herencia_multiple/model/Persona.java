package com.herencia_multiple.herencia_multiple.model;

public abstract class Persona {

    private String nombre;
    private String correo;

    public Persona(String nombre, String correo) {
        setNombre(nombre);
        setCorreo(correo);
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        if (correo == null || correo.isBlank() || !correo.contains("@")) {
            throw new IllegalArgumentException("El correo es inválido");
        }
        this.correo = correo;
    }

}
