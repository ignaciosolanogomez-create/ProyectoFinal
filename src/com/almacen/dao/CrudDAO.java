package com.almacen.dao;

import java.sql.SQLException;
import java.util.List;


/** Las operaciones básicas que van a tener todos los DAO: listar, insertar, actualizar y eliminar. */
public interface CrudDAO<T> {
    List<T> listar() throws SQLException;
    void insertar(T entidad) throws SQLException;
    void actualizar(T entidad) throws SQLException;
    void eliminar(int id) throws SQLException;
}
