package com.almacen.model;

/**
 * Interfaz para las cosas que saben describirse.
 * POLIMORFISMO: las ventanas solo llaman a descripción() y no les importa
 * si es un usuario o un producto, cada uno contesta a su manera.
 */
public interface Describible {
    String descripcion();
}
