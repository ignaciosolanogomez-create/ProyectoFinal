package com.almacen.ui;

import com.almacen.dao.UsuarioDAO;
import com.almacen.model.Usuario;
import com.almacen.util.Seguridad;
import com.almacen.util.Validador;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Ventana de registro de nuevos usuarios. */
public class RegistroFrame extends BaseFrame {
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private JTextField txtNombre, txtApellido, txtUsuario, txtTelefono, txtEmail;
    private JPasswordField txtClave, txtConfirmar;

    public RegistroFrame(BaseFrame anterior) {
        super("Registro", anterior);
        iniciar(520, 560);
    }

    @Override
    protected JComponent construirContenido() {
        JPanel root = panel(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(7, 12, 7, 12);
        gc.fill = GridBagConstraints.HORIZONTAL;

        JLabel t = Estilos.titulo("Registro de Usuario");
        gc.gridx = 0; gc.gridy = 0; gc.gridwidth = 2; gc.insets = new Insets(10, 12, 16, 12);
        root.add(t, gc);

        txtNombre = Estilos.campo();
        txtApellido = Estilos.campo();
        txtUsuario = Estilos.campo();
        txtTelefono = Estilos.campo();
        txtEmail = Estilos.campo();
        txtClave = Estilos.campoClave();
        txtConfirmar = Estilos.campoClave();

        String[] etiquetas = {"Nombre:", "Apellido:", "Nombre de Usuario:", "Teléfono:",
                "Correo Electrónico:", "Contraseña:", "Confirmar Contraseña:"};
        JComponent[] campos = {txtNombre, txtApellido, txtUsuario, txtTelefono, txtEmail, txtClave, txtConfirmar};
        gc.gridwidth = 1; gc.insets = new Insets(7, 12, 7, 12);
        for (int i = 0; i < etiquetas.length; i++) {
            gc.gridy = i + 1; gc.gridx = 0; gc.weightx = 0;
            root.add(Estilos.etiqueta(etiquetas[i]), gc);
            gc.gridx = 1; gc.weightx = 1;
            root.add(campos[i], gc);
        }

        BotonRedondeado btnRegistrar = Estilos.boton("Registrar", null, true);
        BotonRedondeado btnVolver = Estilos.boton("Volver", Iconos.volver(16, Estilos.colorIcono(false)), false);
        btnRegistrar.addActionListener(e -> registrar());
        btnVolver.addActionListener(e -> volver());
        JPanel botones = panel(new FlowLayout(FlowLayout.CENTER, 18, 0));
        botones.add(btnRegistrar);
        botones.add(btnVolver);
        gc.gridy = 8; gc.gridx = 0; gc.gridwidth = 2; gc.insets = new Insets(18, 12, 10, 12);
        root.add(botones, gc);
        getRootPane().setDefaultButton(btnRegistrar);
        return root;
    }

    private void registrar() {
        String clave = new String(txtClave.getPassword());
        String confirmar = new String(txtConfirmar.getPassword());

        // 1) Todos los campos son obligatorios: se indica cuáles faltan
        List<String> faltan = new ArrayList<>();
        if (Validador.vacio(txtNombre.getText())) faltan.add("Nombre");
        if (Validador.vacio(txtApellido.getText())) faltan.add("Apellido");
        if (Validador.vacio(txtUsuario.getText())) faltan.add("Nombre de Usuario");
        if (Validador.vacio(txtTelefono.getText())) faltan.add("Teléfono");
        if (Validador.vacio(txtEmail.getText())) faltan.add("Correo Electrónico");
        if (Validador.vacio(clave)) faltan.add("Contraseña");
        if (Validador.vacio(confirmar)) faltan.add("Confirmar Contraseña");
        if (!faltan.isEmpty()) {
            error("Todos los campos son obligatorios. Falta completar: " + String.join(", ", faltan));
            return;
        }
        // 2) Formato
        if (!Validador.telefonoValido(txtTelefono.getText().trim())) {
            error("El teléfono no es válido (use solo números, guiones o paréntesis)."); return;
        }
        if (!Validador.emailValido(txtEmail.getText().trim())) {
            error("El correo electrónico no es válido."); return;
        }
        // 3) Contraseñas iguales
        if (!clave.equals(confirmar)) {
            error("La contraseña y la confirmación de la contraseña no coinciden.");
            return;
        }
        try {
            if (usuarioDAO.existeUserName(txtUsuario.getText().trim(), 0)) {
                error("El nombre de usuario ya existe, elija otro.");
                return;
            }
            Usuario u = new Usuario(0, txtUsuario.getText().trim(), txtNombre.getText().trim(),
                    txtApellido.getText().trim(), txtTelefono.getText().trim(),
                    txtEmail.getText().trim(), Seguridad.sha256(clave));
            usuarioDAO.insertar(u);
            info("Usuario registrado correctamente. Ya puede iniciar sesión.");
            volver();
        } catch (SQLException ex) {
            errorBD(ex);
        }
    }
}
