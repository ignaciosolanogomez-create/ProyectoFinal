package com.almacen.dao;

import com.almacen.db.Conexion;
import com.almacen.model.Usuario;
import com.almacen.util.Seguridad;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de usuarios (el patrón DAO que vimos en clase).
 * La idea es que las ventanas no hablen directo con la base de datos:
 * todo lo de usuarios se hace aquí con SQL.
 *
 * La tabla usuarios tiene estas columnas:
 * idUser, UserName, Nombre, Apellido, Telefono, Email, Password,
 * created_at, updated_at, deleted_at
 *
 * No borro las filas de verdad: les pongo una fecha en deleted_at y ya no aparecen.
 */
public class UsuarioDAO implements CrudDAO<Usuario> {

    private static final String COLUMNAS = "idUser, UserName, Nombre, Apellido, Telefono, Email, Password";

    @Override
    public List<Usuario> listar() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT " + COLUMNAS + " FROM usuarios WHERE deleted_at IS NULL ORDER BY Nombre, Apellido";
        try (Connection c = Conexion.getInstancia().obtener();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    // si el usuario y la contraseña coinciden devuelve el usuario; si no, devuelve null
    public Usuario autenticar(String userName, String passwordPlano) throws SQLException {
        String sql = "SELECT " + COLUMNAS + " FROM usuarios WHERE UserName = ? AND Password = ? AND deleted_at IS NULL";
        try (Connection c = Conexion.getInstancia().obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, userName);
            ps.setString(2, Seguridad.sha256(passwordPlano));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    public boolean existeUserName(String userName, int excluirId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE UserName = ? AND idUser <> ? AND deleted_at IS NULL";
        try (Connection c = Conexion.getInstancia().obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, userName);
            ps.setInt(2, excluirId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }

    // ojo: la contraseña tiene que venir ya cifrada con SHA-256, no en texto plano
    @Override
    public void insertar(Usuario u) throws SQLException {
        String sql = "INSERT INTO usuarios (UserName, Nombre, Apellido, Telefono, Email, Password) VALUES (?,?,?,?,?,?)";
        try (Connection c = Conexion.getInstancia().obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.getUserName());
            ps.setString(2, u.getNombre());
            ps.setString(3, u.getApellido());
            ps.setString(4, u.getTelefono());
            ps.setString(5, u.getEmail());
            ps.setString(6, u.getPassword());
            ps.executeUpdate();
        }
    }

    // actualizo los datos, y la contraseña solo la cambio si escribieron una nueva
    @Override
    public void actualizar(Usuario u) throws SQLException {
        boolean cambiaClave = u.getPassword() != null && !u.getPassword().isEmpty();
        String sql = "UPDATE usuarios SET UserName=?, Nombre=?, Apellido=?, Telefono=?, Email=?"
                + (cambiaClave ? ", Password=?" : "") + " WHERE idUser=?";
        try (Connection c = Conexion.getInstancia().obtener();
             PreparedStatement ps = c.prepareStatement(sql)) {
            int i = 1;
            ps.setString(i++, u.getUserName());
            ps.setString(i++, u.getNombre());
            ps.setString(i++, u.getApellido());
            ps.setString(i++, u.getTelefono());
            ps.setString(i++, u.getEmail());
            if (cambiaClave) ps.setString(i++, u.getPassword());
            ps.setInt(i, u.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        // no borro la fila de verdad: solo le pongo la fecha en deleted_at para que no aparezca en la lista
        try (Connection c = Conexion.getInstancia().obtener();
             PreparedStatement ps = c.prepareStatement("UPDATE usuarios SET deleted_at = NOW() WHERE idUser = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Usuario mapear(ResultSet rs) throws SQLException {
        return new Usuario(rs.getInt("idUser"), rs.getString("UserName"), rs.getString("Nombre"),
                rs.getString("Apellido"), rs.getString("Telefono"), rs.getString("Email"),
                rs.getString("Password"));
    }
}
