package com.almacen.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



/**
 * Esta clase es la que se conecta con la base de datos.
 * Usé el patrón Singleton (lo vimos en clase): así en todo el programa hay una sola
 * conexión y no estoy creando una nueva en cada ventana.
 */
public final class Conexion {
    private static final String JDBC_URL = "jdbc:mysql://mysql-2773bfae-mysql-p1.g.aivencloud.com:12384/almacenitlafinal?sslMode=REQUIRED&serverTimezone=UTC";
    private static final String USERNAME = "estudiantes";
    private static final String PASSWORD = "ITLA_P1!r8K4xN7mQ2vL9";

    // aquí se guarda la única instancia que va a existir
    private static Conexion instancia;

    private Conexion() {
    }


    // si no existe la instancia la creo, y si ya existe devuelvo la misma (así funciona el Singleton)
    public static synchronized Conexion getInstancia() {
        if (instancia == null) {
            instancia = new Conexion();
        }
        return instancia;
    }


    public Connection obtener() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
    }
}
