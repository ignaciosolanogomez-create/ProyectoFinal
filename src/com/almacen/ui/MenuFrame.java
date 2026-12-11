package com.almacen.ui;

import com.almacen.model.Usuario;

import javax.swing.*;
import java.awt.*;

/** Menú principal: desde aquí se entra a Gestión de Usuarios, Gestión de Productos o se cierra la sesión. */
public class MenuFrame extends BaseFrame {
    private final Usuario usuarioActual;

    public MenuFrame(Usuario usuarioActual) {
        super("Menú Principal", null);
        this.usuarioActual = usuarioActual;
        iniciar(640, 460);
    }

    @Override
    protected JComponent construirContenido() {
        JPanel root = panel(new BorderLayout(0, 16));
        root.setBorder(BorderFactory.createEmptyBorder(22, 30, 22, 30));

        JLabel titulo = new JLabel("<html><div style='text-align:center'>Sistema de Gestión<br>de Productos de Almacén</div></html>",
                SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(Estilos.TEXTO);
        JLabel bienvenida = Estilos.etiqueta("Bienvenido, " + usuarioActual.getNombreCompleto());
        bienvenida.setHorizontalAlignment(SwingConstants.CENTER);
        JPanel norte = panel(new BorderLayout(0, 6));
        norte.add(titulo, BorderLayout.CENTER);
        norte.add(bienvenida, BorderLayout.SOUTH);
        root.add(norte, BorderLayout.NORTH);

        JPanel centro = panel(new GridLayout(1, 2, 24, 0));
        centro.add(botonGrande("Gestión de Usuarios", Iconos.usuarios(84, Estilos.AZUL), this::abrirUsuarios));
        centro.add(botonGrande("Gestión de Productos", Iconos.producto(84, Estilos.AZUL), this::abrirProductos));
        root.add(centro, BorderLayout.CENTER);

        BotonRedondeado cerrar = Estilos.boton("Cerrar Sesión", Iconos.salir(18, Estilos.colorIcono(false)), false);
        cerrar.addActionListener(e -> cerrarSesion());
        JPanel sur = panel(new FlowLayout(FlowLayout.CENTER));
        sur.add(cerrar);
        root.add(sur, BorderLayout.SOUTH);
        return root;
    }

    private BotonRedondeado botonGrande(String texto, Icon icono, Runnable accion) {
        BotonRedondeado b = new BotonRedondeado("<html><div style='text-align:center'>" + texto.replace(" de ", " de<br>") + "</div></html>",
                icono, Estilos.AZUL_CLARO, Estilos.TEXTO);
        b.setVerticalTextPosition(SwingConstants.BOTTOM);
        b.setHorizontalTextPosition(SwingConstants.CENTER);
        b.setIconTextGap(14);
        b.setFont(new Font("Segoe UI", Font.BOLD, 17));
        b.addActionListener(e -> accion.run());
        return b;
    }

    private void abrirUsuarios() {
        setVisible(false);
        new UsuariosFrame(this, usuarioActual).setVisible(true);
    }

    private void abrirProductos() {
        setVisible(false);
        new ProductosFrame(this).setVisible(true);
    }

    private void cerrarSesion() {
        dispose();
        new LoginFrame().setVisible(true); // al cerrar sesión se muestra de nuevo el login
    }
}
