package com.almacen.model;

/**
 * Producto es un artículo del almacén.
 * Los datos son privados y se manejan con getters y setters (encapsulamiento).
 * También tiene descripcion(), pero responde diferente que un usuario (polimorfismo).
 */
public class Producto implements Describible {
    private int id;
    private String nombre;
    private String marca;
    private String categoria;
    private int precio;
    private int cantidad;

    public Producto(int id, String nombre, String marca, String categoria, int precio, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.marca = marca;
        this.categoria = categoria;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public int getPrecio() { return precio; }
    public void setPrecio(int precio) { this.precio = precio; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    @Override
    public String descripcion() {
        return "el producto \"" + nombre + "\" (" + marca + ")";
    }
}
