package com.almacen.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

/** Aquí creo los componentes con la apariencia que comparten todas las ventanas. */
public final class Estilos {
    public static final Color AZUL = new Color(0x1F5FBF);
    public static final Color AZUL_CLARO = new Color(0xDCE9FA);
    public static final Color AZUL_BORDE = new Color(0x7FA6DB);
    public static final Color FONDO = new Color(0xF4F7FC);
    public static final Color GRIS = new Color(0xDDE2EA);
    public static final Color TEXTO = new Color(0x1B2A41);

    public static final Font NORMAL = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font NEGRITA = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font TITULO = new Font("Segoe UI", Font.BOLD, 24);

    private Estilos() {}

    public static JLabel titulo(String texto) {
        JLabel l = new JLabel(texto, SwingConstants.CENTER);
        l.setFont(TITULO);
        l.setForeground(TEXTO);
        return l;
    }

    public static JLabel etiqueta(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(NORMAL);
        l.setForeground(TEXTO);
        return l;
    }

    public static JTextField campo() {
        JTextField t = new JTextField(18);
        t.setFont(NORMAL);
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AZUL_BORDE), new EmptyBorder(5, 8, 5, 8)));
        return t;
    }

    public static JPasswordField campoClave() {
        JPasswordField t = new JPasswordField(18); // el texto se muestra oculto (••••), por eso uso JPasswordField
        t.setFont(NORMAL);
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AZUL_BORDE), new EmptyBorder(5, 8, 5, 8)));
        return t;
    }

    /** Si primario es true, el botón es azul con texto blanco; si no, gris. */
    public static BotonRedondeado boton(String texto, Icon icono, boolean primario) {
        return new BotonRedondeado(texto, icono, primario ? AZUL : GRIS, primario ? Color.WHITE : TEXTO);
    }

    public static Color colorIcono(boolean primario) { return primario ? Color.WHITE : TEXTO; }

    /** Le da el estilo a una tabla y la devuelve dentro de un JScrollPane. */
    public static JScrollPane tabla(JTable t) {
        t.setFont(NORMAL);
        t.setRowHeight(28);
        t.setGridColor(new Color(0xCBD6E6));
        t.setSelectionBackground(AZUL_CLARO);
        t.setSelectionForeground(TEXTO);
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.setFillsViewportHeight(true);
        t.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel, boolean foc, int r, int c) {
                Component comp = super.getTableCellRendererComponent(tb, v, sel, foc, r, c);
                if (!sel) comp.setBackground(r % 2 == 0 ? Color.WHITE : new Color(0xF0F5FC));
                setBorder(new EmptyBorder(0, 8, 0, 8));
                return comp;
            }
        });
        JTableHeader h = t.getTableHeader();
        h.setFont(NEGRITA);
        h.setBackground(AZUL_CLARO);
        h.setForeground(TEXTO);
        h.setReorderingAllowed(false);
        JScrollPane sp = new JScrollPane(t);
        sp.setBorder(BorderFactory.createLineBorder(AZUL_BORDE));
        return sp;
    }
}
