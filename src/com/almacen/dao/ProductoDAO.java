package com.almacen.dao;

import com.almacen.db.Conexion;
import com.almacen.model.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de productos (PATRÓN DAO).
 * Aquí están todas las consultas SQL de los productos.
 *
 * La tabla productos tiene estas columnas:
 * id, nombre, marca, categoria, precio, cantidad, created_at, updated_at, deleted_at
 *
 * Igual que en usuarios, no borro las filas: les pongo fecha en deleted_at.
 */
public class ProductoDAO implements CrudDAO<Producto> {

    @Override
    public List<Producto> listar() throws SQLException {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, marca, categoria, precio, cantidad FROM productos "
                + "WHERE deleted_at IS NULL ORDER BY nombre";
        try (Connection c = Conexion.getInstancia().obtener();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Producto(rs.getInt("id"), rs.getString("nombre"), rs.getString("marca"),
                        rs.getString("categoria"), rs.getInt("precio"), rs.getInt("cantidad")));
            }
        }
        return lista;
    }

    @Override
    public void insertar(Producto p) throws SQLException {
        String sql = "INSERT INTO productos (nombre, marca, categoria, precio, cantidad) VALUES (?,?,?,?,?)";
        try (Connection c = Conexion.getInstancia().obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getMarca());
            ps.setString(3, p.getCategoria());
            ps.setInt(4, p.getPrecio());
            ps.setInt(5, p.getCantidad());
            ps.executeUpdate();
        }
    }

    @Override
    public void actualizar(Producto p) throws SQLException {
        String sql = "UPDATE productos SET nombre=?, marca=?, categoria=?, precio=?, cantidad=? WHERE id=?";
        try (Connection c = Conexion.getInstancia().obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getMarca());
            ps.setString(3, p.getCategoria());
            ps.setInt(4, p.getPrecio());
            ps.setInt(5, p.getCantidad());
            ps.setInt(6, p.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        // no borro la fila de verdad, solo le pongo la fecha para que no aparezca en la lista
        try (Connection c = Conexion.getInstancia().obtener();
             PreparedStatement ps = c.prepareStatement("UPDATE productos SET deleted_at = NOW() WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
