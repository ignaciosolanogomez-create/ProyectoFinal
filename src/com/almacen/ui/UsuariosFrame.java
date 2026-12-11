package com.almacen.ui;

import com.almacen.dao.UsuarioDAO;
import com.almacen.model.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Listado de usuarios registrados con los botones Nuevo, Actualizar, Eliminar y Volver.
 * Uso UsuarioDAO para sacar y cambiar los datos de la base de datos.
 */
public class UsuariosFrame extends BaseFrame {
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final Usuario usuarioActual;
    private final List<Usuario> usuarios = new ArrayList<>();
    private DefaultTableModel modelo;
    private JTable tabla;

    public UsuariosFrame(BaseFrame anterior, Usuario usuarioActual) {
        super("Gestión de Usuarios", anterior);
        this.usuarioActual = usuarioActual;
        iniciar(860, 440);
        cargar();
    }

    @Override
    protected JComponent construirContenido() {
        JPanel root = panel(new BorderLayout(16, 0));
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        modelo = new DefaultTableModel(new String[]{"Nombre", "Apellido", "Teléfono", "Correo Electrónico", "Usuario"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        tabla.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) actualizar();
            }
        });
        root.add(Estilos.tabla(tabla), BorderLayout.CENTER);

        BotonRedondeado btnNuevo = Estilos.boton("Nuevo", Iconos.mas(18, Estilos.colorIcono(true)), true);
        BotonRedondeado btnActualizar = Estilos.boton("Actualizar", Iconos.editar(18, Estilos.colorIcono(false)), false);
        BotonRedondeado btnEliminar = Estilos.boton("Eliminar", Iconos.eliminar(18, Estilos.colorIcono(false)), false);
        BotonRedondeado btnVolver = Estilos.boton("Volver", Iconos.volver(18, Estilos.colorIcono(false)), false);
        btnNuevo.addActionListener(e -> nuevo());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnVolver.addActionListener(e -> volver());

        JPanel botones = panel(new GridLayout(0, 1, 0, 14));
        botones.add(btnNuevo);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnVolver);
        JPanel lateral = panel(new BorderLayout());
        lateral.add(botones, BorderLayout.NORTH);
        root.add(lateral, BorderLayout.EAST);
        return root;
    }

    /** Vuelve a cargar la tabla desde la base de datos, así los cambios se ven al momento. */
    private void cargar() {
        try {
            usuarios.clear();
            usuarios.addAll(usuarioDAO.listar());
            modelo.setRowCount(0);
            for (Usuario u : usuarios) {
                modelo.addRow(new Object[]{u.getNombre(), u.getApellido(), u.getTelefono(), u.getEmail(), u.getUserName()});
            }
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private Usuario seleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            info("Seleccione un usuario de la lista.");
            return null;
        }
        return usuarios.get(tabla.convertRowIndexToModel(fila));
    }

    private void nuevo() {
        new UsuarioDialog(this, null, this::cargar).setVisible(true);
    }

    private void actualizar() {
        Usuario u = seleccionado();
        if (u == null) return;
        new UsuarioDialog(this, u, this::cargar).setVisible(true);
    }

    private void eliminar() {
        Usuario u = seleccionado();
        if (u == null) return;
        if (u.getId() == usuarioActual.getId()) {
            error("No puede eliminar el usuario con el que inició sesión.");
            return;
        }
        // polimorfismo: descripcion() devuelve el texto adecuado según el tipo de objeto
        if (!confirmar("¿Seguro que desea eliminar " + u.descripcion() + "?")) return;
        try {
            usuarioDAO.eliminar(u.getId());
            cargar();
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }
}
