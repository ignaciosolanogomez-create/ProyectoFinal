package com.almacen.model;

/**
 * Usuario es una persona que puede entrar al sistema.
 * Hereda de Persona el nombre, apellido, teléfono y correo, y aquí solo agrego
 * el nombre de usuario y la contraseña (eso es la herencia).
 * También cambio el método descripcion() para que diga otra cosa (polimorfismo).
 */
public class Usuario extends Persona {
    private int id;
    private String userName;
    private String password; // se guarda cifrada con SHA-256 (ver util.Seguridad)

    public Usuario(int id, String userName, String nombre, String apellido,
                   String telefono, String email, String password) {
        super(nombre, apellido, telefono, email);
        this.id = id;
        this.userName = userName;
        this.password = password;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String descripcion() {
        return "el usuario \"" + userName + "\" (" + getNombreCompleto() + ")";
    }
}
