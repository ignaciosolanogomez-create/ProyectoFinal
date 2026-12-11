package com.almacen.model;

/**
 * Interfaz para las cosas que saben describirse.
 * Esto es polimorfismo: las ventanas solo llaman a descripcion() y no les importa
 * si es un usuario o un producto, porque cada uno contesta a su manera.
 */
public interface Describible {
    String descripcion();
}
