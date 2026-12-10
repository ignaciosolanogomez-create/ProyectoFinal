package com.almacen.ui;

import javax.swing.*;
import java.awt.*;

/**
 * BaseFrame es la ventana base, o sea que todas las demás ventanas heredan de aquí.
 * ABSTRACCIÓN Y HERENCIA: así todas comparten el mismo código para armar la ventana.
 *
 * PATRÓN TEMPLATE METHOD: el método iniciar() siempre hace lo mismo (arma la ventana),
 * y lo único que cambia es construirContenido(), que cada ventana hija decide.
 */
public abstract class BaseFrame extends JFrame {
    protected final BaseFrame anterior; // ventana a la que se regresa con "Volver"

    protected BaseFrame(String titulo, BaseFrame anterior) {
        super(titulo);
        this.anterior = anterior;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    /** Cada ventana construye su propio contenido . */
    protected abstract JComponent construirContenido();

    /** Método plantilla: se llama al final del constructor de cada subclase. */
    protected final void iniciar(int ancho, int alto) {
        getContentPane().setBackground(Estilos.FONDO);
        setLayout(new BorderLayout());
        add(construirContenido(), BorderLayout.CENTER);
        setSize(ancho, alto);
        setMinimumSize(new Dimension(ancho * 3 / 4, alto * 3 / 4));
        setLocationRelativeTo(anterior);
    }

    /** Cierra esta ventana y muestra la anterior. */
    protected void volver() {
        dispose();
        if (anterior != null) anterior.setVisible(true);
    }

    protected void error(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    protected void info(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    protected boolean confirmar(String mensaje) {
        return JOptionPane.showConfirmDialog(this, mensaje, "Confirmar",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }

    protected void errorBD(Exception ex) {
        error("Error con la base de datos:\n" + ex.getMessage());
    }

    /** Panel con relleno y fondo de la aplicación. */
    protected static JPanel panel(LayoutManager lm) {
        JPanel p = new JPanel(lm);
        p.setBackground(Estilos.FONDO);
        return p;
    }
}
