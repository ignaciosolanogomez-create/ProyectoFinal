package com.almacen.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



/**
 * Esta clase es la que se conecta con la base de datos.
 * PATRÓN SINGLETON: hice esto para que en todo el programa haya una sola Conexión
 * y no esté creando una nueva en cada ventana.
 */
public final class Conexion {
    // aqui se guarda la unica instancia que va a existir
    private static Conexion instancia;

    private final String url;
    private final String usuario;
    private final String clave;

    private Conexion() {
        this.url = env("DB_URL",
                "jdbc:mysql://mysql-2773bfae-mysql-p1.g.aivencloud.com:12384/almacenitlafinal");
        this.usuario = env("DB_USER", "avnadmin");
        this.clave = env("DB_PASSWORD", "AVNS_vIImgKr7gPuXTjN-LK5");
    }


    // si no existe la instancia la creo, y si ya existe devuelvo la misma (esto es el singleton)
    public static synchronized Conexion getInstancia() {
        if (instancia == null) {
            instancia = new Conexion();
        }
        return instancia;
    }


    public Connection obtener() throws SQLException {
        return DriverManager.getConnection(url, usuario, clave);
    }

    private static String env(String nombre, String porDefecto) {
        String v = System.getenv(nombre);
        return (v == null || v.isBlank()) ? porDefecto : v;
    }
}
