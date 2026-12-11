package com.almacen.model;

/**
 * Persona es una clase abstracta: no se puede crear una Persona directo,
 * solo sirve de base para otras clases como Usuario.
 *
 * Aquí puse lo que tienen en común todas las personas (nombre, apellido,
 * teléfono y correo) para no repetirlo en cada clase; eso es la abstracción.
 * Y los datos son privados, se leen o se cambian con getters y setters
 * (encapsulamiento).
 */
public abstract class Persona implements Describible {
    private String nombre;
    private String apellido;
    private String telefono;
    private String email;

    protected Persona(String nombre, String apellido, String telefono, String email) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNombreCompleto() { return nombre + " " + apellido; }

    /** Este método es abstracto: cada tipo de persona lo define a su manera. */
    @Override
    public abstract String descripcion();
}
