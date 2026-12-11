package com.almacen.ui;

import com.almacen.dao.ProductoDAO;
import com.almacen.model.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/** Listado de productos del almacén con los botones Nuevo, Editar, Eliminar y Volver (el CRUD). */
public class ProductosFrame extends BaseFrame {
    private static final DecimalFormat MONEDA = new DecimalFormat("$#,##0.00");

    private final ProductoDAO productoDAO = new ProductoDAO();
    private final List<Producto> productos = new ArrayList<>();
    private DefaultTableModel modelo;
    private JTable tabla;

    public ProductosFrame(BaseFrame anterior) {
        super("Gestión de Productos", anterior);
        iniciar(900, 440);
        cargar();
    }

    @Override
    protected JComponent construirContenido() {
        JPanel root = panel(new BorderLayout(16, 0));
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        modelo = new DefaultTableModel(new String[]{"Nombre", "Marca", "Categoría", "Precio", "Cantidad Disponible"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modelo);
        // al hacer clic en un producto del listado se abre el formulario con sus datos
        tabla.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1 && tabla.rowAtPoint(e.getPoint()) >= 0) editar();
            }
        });
        root.add(Estilos.tabla(tabla), BorderLayout.CENTER);

        BotonRedondeado btnNuevo = Estilos.boton("Nuevo", Iconos.mas(18, Estilos.colorIcono(true)), true);
        BotonRedondeado btnEditar = Estilos.boton("Editar", Iconos.editar(18, Estilos.colorIcono(false)), false);
        BotonRedondeado btnEliminar = Estilos.boton("Eliminar", Iconos.eliminar(18, Estilos.colorIcono(false)), false);
        BotonRedondeado btnVolver = Estilos.boton("Volver", Iconos.volver(18, Estilos.colorIcono(false)), false);
        btnNuevo.addActionListener(e -> nuevo());
        btnEditar.addActionListener(e -> editar());
        btnEliminar.addActionListener(e -> eliminar());
        btnVolver.addActionListener(e -> volver());

        JPanel botones = panel(new GridLayout(0, 1, 0, 14));
        botones.add(btnNuevo);
        botones.add(btnEditar);
        botones.add(btnEliminar);
        botones.add(btnVolver);
        JPanel lateral = panel(new BorderLayout());
        lateral.add(botones, BorderLayout.NORTH);
        root.add(lateral, BorderLayout.EAST);
        return root;
    }

    /** Vuelve a cargar el listado desde la base de datos, así los cambios se ven al momento. */
    private void cargar() {
        try {
            productos.clear();
            productos.addAll(productoDAO.listar());
            modelo.setRowCount(0);
            for (Producto p : productos) {
                modelo.addRow(new Object[]{p.getNombre(), p.getMarca(), p.getCategoria(),
                        MONEDA.format(p.getPrecio()), p.getCantidad()});
            }
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private Producto seleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            info("Seleccione un producto de la lista.");
            return null;
        }
        return productos.get(tabla.convertRowIndexToModel(fila));
    }

    private void nuevo() {
        new ProductoDialog(this, null, this::cargar).setVisible(true);
    }

    private void editar() {
        Producto p = seleccionado();
        if (p != null) new ProductoDialog(this, p, this::cargar).setVisible(true);
    }

    private void eliminar() {
        Producto p = seleccionado();
        if (p == null) return;
        if (!confirmar("¿Seguro que desea eliminar " + p.descripcion() + "?")) return; // polimorfismo
        try {
            productoDAO.eliminar(p.getId());
            cargar();
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }
}
