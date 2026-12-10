package com.almacen.model;

/**
 * Usuario es una persona que puede entrar al sistema.
 * HERENCIA: hereda de Persona el nombre, apellido, teléfono y correo,
 * y aquí solo agrego el usuario y la contraseña.
 * POLIMORFISMO: cambio el método descripción() para que diga otra cosa.
 */
public class Usuario extends Persona {
    private int id;
    private String userName;
    private String password; // se guarda como hash SHA-256 (ver util.Seguridad)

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
