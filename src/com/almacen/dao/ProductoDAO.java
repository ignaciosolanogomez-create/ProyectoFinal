package com.almacen.dao;

import com.almacen.db.Conexion;
import com.almacen.model.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de productos .
 * Aquí están todas las consultas SQL de los productos.
 *
 * La tabla productos tiene estas columnas:
 * idProducto, NombreProducto, MarcaProducto, CategoriaProducto, PrecioProducto,
 * StockProducto, created_at, updated_at, deleted_at
 *
 * Igual que en usuarios, no borro las filas de verdad: solo les pongo una fecha
 * en deleted_at para que dejen de aparecer en la lista.
 */
public class ProductoDAO implements CrudDAO<Producto> {

    @Override
    public List<Producto> listar() throws SQLException {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT idProducto, NombreProducto, MarcaProducto, CategoriaProducto, PrecioProducto, StockProducto "
                + "FROM productos WHERE deleted_at IS NULL ORDER BY NombreProducto";
        try (Connection c = Conexion.getInstancia().obtener();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Producto(rs.getInt("idProducto"), rs.getString("NombreProducto"),
                        rs.getString("MarcaProducto"), rs.getString("CategoriaProducto"),
                        rs.getInt("PrecioProducto"), rs.getInt("StockProducto")));
            }
        }
        return lista;
    }

    @Override
    public void insertar(Producto p) throws SQLException {
        String sql = "INSERT INTO productos (NombreProducto, MarcaProducto, CategoriaProducto, PrecioProducto, StockProducto) "
                + "VALUES (?,?,?,?,?)";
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
        String sql = "UPDATE productos SET NombreProducto=?, MarcaProducto=?, CategoriaProducto=?, PrecioProducto=?, StockProducto=? "
                + "WHERE idProducto=?";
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
        // no borro la fila de verdad: solo le pongo la fecha en deleted_at para que no aparezca en la lista
        try (Connection c = Conexion.getInstancia().obtener();
             PreparedStatement ps = c.prepareStatement("UPDATE productos SET deleted_at = NOW() WHERE idProducto = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
