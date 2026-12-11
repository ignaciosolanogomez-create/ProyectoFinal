package com.almacen.ui;

import javax.swing.*;
import java.awt.*;

/** Botón con esquinas redondeadas y un efecto cuando pasas el mouse por encima. */
public class BotonRedondeado extends JButton {
    private final Color base;

    public BotonRedondeado(String texto, Icon icono, Color fondo, Color textoColor) {
        super(texto, icono);
        this.base = fondo;
        setForeground(textoColor);
        setFont(Estilos.NEGRITA);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setRolloverEnabled(true);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setMargin(new Insets(8, 16, 8, 16));
        setIconTextGap(8);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Color c = base;
        if (!isEnabled()) c = Estilos.GRIS;
        else if (getModel().isPressed()) c = base.darker();
        else if (getModel().isRollover()) c = base.brighter();
        g2.setColor(c);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
        g2.setColor(c.darker());
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
        g2.dispose();
        super.paintComponent(g);
    }
}
