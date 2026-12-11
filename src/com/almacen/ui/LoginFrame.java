package com.almacen.ui;

import com.almacen.dao.UsuarioDAO;
import com.almacen.model.Usuario;
import com.almacen.util.Validador;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

/** Ventana de inicio de sesión. Hereda de BaseFrame para reutilizar lo de la ventana. */
public class LoginFrame extends BaseFrame {
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private JTextField txtUsuario;
    private JPasswordField txtClave;

    public LoginFrame() {
        super("Login", null);
        iniciar(560, 420);
    }

    @Override
    protected JComponent construirContenido() {
        JPanel root = panel(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(8, 10, 8, 10);
        gc.fill = GridBagConstraints.HORIZONTAL;

        // Cabecera: logo + título
        JLabel cabecera = new JLabel("<html><div style='text-align:center'>Sistema de Gestión<br>de Productos de Almacén</div></html>",
                Iconos.producto(76, Estilos.AZUL), SwingConstants.CENTER);
        cabecera.setFont(new Font("Segoe UI", Font.BOLD, 22));
        cabecera.setForeground(Estilos.TEXTO);
        cabecera.setIconTextGap(18);
        gc.gridx = 0; gc.gridy = 0; gc.gridwidth = 2; gc.insets = new Insets(10, 10, 22, 10);
        root.add(cabecera, gc);

        gc.gridwidth = 1; gc.insets = new Insets(8, 10, 8, 10);
        txtUsuario = Estilos.campo();
        txtClave = Estilos.campoClave();

        gc.gridy = 1; gc.gridx = 0; gc.weightx = 0;
        root.add(Estilos.etiqueta("Nombre de Usuario:"), gc);
        gc.gridx = 1; gc.weightx = 1;
        root.add(txtUsuario, gc);
        gc.gridy = 2; gc.gridx = 0; gc.weightx = 0;
        root.add(Estilos.etiqueta("Contraseña:"), gc);
        gc.gridx = 1; gc.weightx = 1;
        root.add(txtClave, gc);

        BotonRedondeado btnEntrar = Estilos.boton("Entrar", null, true);
        BotonRedondeado btnRegistro = Estilos.boton("Registrarse", null, false);
        btnEntrar.addActionListener(e -> iniciarSesion());
        btnRegistro.addActionListener(e -> abrirRegistro());

        JPanel botones = panel(new FlowLayout(FlowLayout.CENTER, 18, 0));
        botones.add(btnEntrar);
        botones.add(btnRegistro);
        gc.gridy = 3; gc.gridx = 0; gc.gridwidth = 2; gc.insets = new Insets(22, 10, 10, 10);
        root.add(botones, gc);

        getRootPane().setDefaultButton(btnEntrar); // Enter inicia sesión
        return root;
    }

    private void iniciarSesion() {
        String usuario = txtUsuario.getText().trim();
        String clave = new String(txtClave.getPassword());
        if (Validador.vacio(usuario) || Validador.vacio(clave)) {
            error("Debe ingresar su usuario y contraseña, si no está registrado debe registrarse");
            return;
        }
        try {
            Usuario u = usuarioDAO.autenticar(usuario, clave);
            if (u == null) {
                error("Usuario o contraseña incorrectos");
                return;
            }
            dispose(); // se cierra la ventana de login
            new MenuFrame(u).setVisible(true);
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }

    private void abrirRegistro() {
        setVisible(false);
        new RegistroFrame(this).setVisible(true);
    }
}
