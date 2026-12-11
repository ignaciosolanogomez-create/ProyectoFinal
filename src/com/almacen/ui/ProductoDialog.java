package com.almacen.ui;

import com.almacen.dao.ProductoDAO;
import com.almacen.model.Producto;
import com.almacen.util.Validador;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

/**
 * Formulario de Nuevo / Editar Producto.
 * Si producto es null es uno nuevo; si no, estoy editando uno que ya existe
 * (y ahí también aparece el botón Eliminar).
 * Al guardar o eliminar, la ventana se cierra y el listado se refresca solo.
 */
public class ProductoDialog extends JDialog {
    private static final String[] CATEGORIAS = {"Electrónica", "Accesorios", "Hogar", "Herramientas", "Oficina", "Otros"};
    private static final String PLACEHOLDER = "Seleccionar...";

    private final ProductoDAO dao = new ProductoDAO();
    private final Producto producto;
    private final Runnable alTerminar;
    private final JTextField txtNombre = Estilos.campo(), txtMarca = Estilos.campo(),
            txtPrecio = Estilos.campo(), txtCantidad = Estilos.campo();
    private final JComboBox<String> cmbCategoria = new JComboBox<>();

    public ProductoDialog(Frame padre, Producto producto, Runnable alTerminar) {
        super(padre, producto == null ? "Nuevo Producto" : "Editar Producto", true);
        this.producto = producto;
        this.alTerminar = alTerminar;

        cmbCategoria.setFont(Estilos.NORMAL);
        cmbCategoria.setEditable(true); // se puede elegir una categoría de la lista o escribir una nueva
        cmbCategoria.addItem(PLACEHOLDER);
        for (String c : CATEGORIAS) cmbCategoria.addItem(c);

        if (producto != null) {
            txtNombre.setText(producto.getNombre());
            txtMarca.setText(producto.getMarca());
            txtPrecio.setText(String.valueOf(producto.getPrecio()));
            txtCantidad.setText(String.valueOf(producto.getCantidad()));
            boolean existe = false;
            for (String c : CATEGORIAS) if (c.equals(producto.getCategoria())) existe = true;
            if (!existe) cmbCategoria.addItem(producto.getCategoria());
            cmbCategoria.setSelectedItem(producto.getCategoria());
        }

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Estilos.FONDO);
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(8, 12, 8, 12);
        gc.fill = GridBagConstraints.HORIZONTAL;
        String[] et = {"Nombre:", "Marca:", "Categoría:", "Precio:", "Cantidad Disponible:"};
        JComponent[] cp = {txtNombre, txtMarca, cmbCategoria, txtPrecio, txtCantidad};
        for (int i = 0; i < et.length; i++) {
            gc.gridy = i; gc.gridx = 0; gc.weightx = 0;
            form.add(Estilos.etiqueta(et[i]), gc);
            gc.gridx = 1; gc.weightx = 1;
            form.add(cp[i], gc);
        }

        BotonRedondeado guardar = Estilos.boton("Guardar", Iconos.guardar(18, Estilos.colorIcono(true)), true);
        BotonRedondeado eliminar = Estilos.boton("Eliminar", Iconos.eliminar(18, Estilos.colorIcono(false)), false);
        BotonRedondeado volver = Estilos.boton("Volver", Iconos.volver(18, Estilos.colorIcono(false)), false);
        guardar.addActionListener(e -> guardar());
        eliminar.addActionListener(e -> eliminar());
        volver.addActionListener(e -> dispose());

        JPanel botones = new JPanel(new GridLayout(0, 1, 0, 12));
        botones.setBackground(Estilos.FONDO);
        botones.add(guardar);
        if (producto != null) botones.add(eliminar); // solo al editar un producto existente
        botones.add(volver);
        JPanel lateral = new JPanel(new BorderLayout());
        lateral.setBackground(Estilos.FONDO);
        lateral.setBorder(BorderFactory.createEmptyBorder(8, 4, 8, 12));
        lateral.add(botones, BorderLayout.NORTH);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Estilos.FONDO);
        root.setBorder(BorderFactory.createEmptyBorder(10, 6, 10, 6));
        root.add(form, BorderLayout.CENTER);
        root.add(lateral, BorderLayout.EAST);
        setContentPane(root);
        getRootPane().setDefaultButton(guardar);
        pack();
        setLocationRelativeTo(padre);
    }

    private void guardar() {
        String nombre = txtNombre.getText().trim();
        String marca = txtMarca.getText().trim();
        // tomo lo que está escrito en el combo: funciona si se eligió una opción o si se escribió
        Object cat = cmbCategoria.getEditor().getItem();
        if (Validador.vacio(nombre) || Validador.vacio(marca) || cat == null || PLACEHOLDER.equals(cat)
                || Validador.vacio(txtPrecio.getText()) || Validador.vacio(txtCantidad.getText())) {
            msg("Todos los campos son obligatorios.");
            return;
        }
        Integer precio = Validador.enteroNoNegativo(txtPrecio.getText());
        Integer cantidad = Validador.enteroNoNegativo(txtCantidad.getText());
        if (precio == null) { msg("El precio debe ser un número entero mayor o igual a 0."); return; }
        if (cantidad == null) { msg("La cantidad debe ser un número entero mayor o igual a 0."); return; }
        try {
            if (producto == null) {
                dao.insertar(new Producto(0, nombre, marca, cat.toString(), precio, cantidad));
            } else {
                producto.setNombre(nombre);
                producto.setMarca(marca);
                producto.setCategoria(cat.toString());
                producto.setPrecio(precio);
                producto.setCantidad(cantidad);
                dao.actualizar(producto);
            }
            dispose();
            alTerminar.run();
        } catch (SQLException ex) {
            msg("Error con la base de datos:\n" + ex.getMessage());
        }
    }

    private void eliminar() {
        int r = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar " + producto.descripcion() + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (r != JOptionPane.YES_OPTION) return;
        try {
            dao.eliminar(producto.getId());
            dispose();
            alTerminar.run();
        } catch (SQLException ex) {
            msg("Error con la base de datos:\n" + ex.getMessage());
        }
    }

    private void msg(String m) {
        JOptionPane.showMessageDialog(this, m, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
