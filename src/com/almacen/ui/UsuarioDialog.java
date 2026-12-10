package com.almacen.ui;

import com.almacen.dao.UsuarioDAO;
import com.almacen.model.Usuario;
import com.almacen.util.Seguridad;
import com.almacen.util.Validador;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

/**
 * Formulario para crear un usuario nuevo o actualizar uno existente.
 * Si el usuario es null es uno nuevo, y si no, se estan editando sus datos.
 */
public class UsuarioDialog extends JDialog {
    private final UsuarioDAO dao = new UsuarioDAO();
    private final Usuario usuario;
    private final Runnable alGuardar;
    private final JTextField txtNombre = Estilos.campo(), txtApellido = Estilos.campo(),
            txtUsuario = Estilos.campo(), txtTelefono = Estilos.campo(), txtEmail = Estilos.campo();
    private final JPasswordField txtClave = Estilos.campoClave();

    public UsuarioDialog(Frame padre, Usuario usuario, Runnable alGuardar) {
        super(padre, usuario == null ? "Nuevo Usuario" : "Actualizar Usuario", true);
        this.usuario = usuario;
        this.alGuardar = alGuardar;

        if (usuario != null) {
            txtNombre.setText(usuario.getNombre());
            txtApellido.setText(usuario.getApellido());
            txtUsuario.setText(usuario.getUserName());
            txtTelefono.setText(usuario.getTelefono());
            txtEmail.setText(usuario.getEmail());
        }

        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Estilos.FONDO);
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(7, 12, 7, 12);
        gc.fill = GridBagConstraints.HORIZONTAL;
        String etiquetaClave = usuario == null ? "Contraseña:" : "Nueva contraseña (opcional):";
        String[] et = {"Nombre:", "Apellido:", "Nombre de Usuario:", "Teléfono:", "Correo Electrónico:", etiquetaClave};
        JComponent[] cp = {txtNombre, txtApellido, txtUsuario, txtTelefono, txtEmail, txtClave};
        for (int i = 0; i < et.length; i++) {
            gc.gridy = i; gc.gridx = 0; gc.weightx = 0;
            p.add(Estilos.etiqueta(et[i]), gc);
            gc.gridx = 1; gc.weightx = 1;
            p.add(cp[i], gc);
        }
        BotonRedondeado guardar = Estilos.boton("Guardar", Iconos.guardar(18, Estilos.colorIcono(true)), true);
        BotonRedondeado cancelar = Estilos.boton("Volver", Iconos.volver(18, Estilos.colorIcono(false)), false);
        guardar.addActionListener(e -> guardar());
        cancelar.addActionListener(e -> dispose());
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        botones.setBackground(Estilos.FONDO);
        botones.add(guardar);
        botones.add(cancelar);
        gc.gridy = et.length; gc.gridx = 0; gc.gridwidth = 2; gc.insets = new Insets(16, 12, 12, 12);
        p.add(botones, gc);

        setContentPane(p);
        getRootPane().setDefaultButton(guardar);
        pack();
        setLocationRelativeTo(padre);
    }

    private void guardar() {
        if (Validador.vacio(txtNombre.getText()) || Validador.vacio(txtApellido.getText())
                || Validador.vacio(txtUsuario.getText()) || Validador.vacio(txtTelefono.getText())
                || Validador.vacio(txtEmail.getText())) {
            msg("Todos los campos (excepto la contraseña) son obligatorios.");
            return;
        }
        String nueva = new String(txtClave.getPassword());
        if (usuario == null && Validador.vacio(nueva)) {
            msg("La contraseña es obligatoria.");
            return;
        }
        if (!Validador.telefonoValido(txtTelefono.getText().trim())) { msg("El teléfono no es válido."); return; }
        if (!Validador.emailValido(txtEmail.getText().trim())) { msg("El correo electrónico no es válido."); return; }
        try {
            int idExcluir = usuario == null ? 0 : usuario.getId();
            if (dao.existeUserName(txtUsuario.getText().trim(), idExcluir)) {
                msg("Ese nombre de usuario ya está en uso.");
                return;
            }
            if (usuario == null) {
                // es un usuario nuevo, lo inserto en la base de datos
                Usuario u = new Usuario(0, txtUsuario.getText().trim(), txtNombre.getText().trim(),
                        txtApellido.getText().trim(), txtTelefono.getText().trim(),
                        txtEmail.getText().trim(), Seguridad.sha256(nueva));
                dao.insertar(u);
            } else {
                usuario.setNombre(txtNombre.getText().trim());
                usuario.setApellido(txtApellido.getText().trim());
                usuario.setUserName(txtUsuario.getText().trim());
                usuario.setTelefono(txtTelefono.getText().trim());
                usuario.setEmail(txtEmail.getText().trim());
                usuario.setPassword(nueva.isEmpty() ? null : Seguridad.sha256(nueva));
                dao.actualizar(usuario);
            }
            dispose();
            alGuardar.run(); // refresca el listado automáticamente
        } catch (SQLException ex) {
            msg("Error con la base de datos:\n" + ex.getMessage());
        }
    }

    private void msg(String m) {
        JOptionPane.showMessageDialog(this, m, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
