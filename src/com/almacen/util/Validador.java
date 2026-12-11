package com.almacen.util;

/** Validaciones que se repiten en los formularios, puestas aquí para reutilizarlas. */
public final class Validador {
    private Validador() {}

    public static boolean vacio(String s) { return s == null || s.trim().isEmpty(); }

    public static boolean emailValido(String s) {
        return s.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    }

    public static boolean telefonoValido(String s) {
        return s.matches("^[0-9+\\-() ]{7,20}$");
    }

    /** Devuelve el número entero, o null si el texto no es un número entero mayor o igual a 0. */
    public static Integer enteroNoNegativo(String s) {
        try {
            int v = Integer.parseInt(s.trim().replace(",", ""));
            return v >= 0 ? v : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
