package com.almacen.ui;

import javax.swing.Icon;
import java.awt.*;
import java.awt.geom.*;

/** Iconos vectoriales dibujados con Java2D (no hace falta ningún archivo de imagen). */
public final class Iconos {
    private interface Pintor { void pintar(Graphics2D g, double s, Color c); }

    private Iconos() {}

    private static Icon crear(int size, Color color, Pintor p) {
        return new Icon() {
            @Override public void paintIcon(Component cmp, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.translate(x, y);
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setStroke(new BasicStroke(Math.max(1.6f, size / 12f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.setColor(color);
                p.pintar(g2, size, color);
                g2.dispose();
            }
            @Override public int getIconWidth() { return size; }
            @Override public int getIconHeight() { return size; }
        };
    }

    private static void ln(Graphics2D g, double s, double x1, double y1, double x2, double y2) {
        g.draw(new Line2D.Double(x1 * s, y1 * s, x2 * s, y2 * s));
    }

    private static Path2D poly(double s, double... xy) {
        Path2D.Double p = new Path2D.Double();
        p.moveTo(xy[0] * s, xy[1] * s);
        for (int i = 2; i < xy.length; i += 2) p.lineTo(xy[i] * s, xy[i + 1] * s);
        p.closePath();
        return p;
    }

    private static Color mezcla(Color c, Color otro, double t) {
        return new Color((int) (c.getRed() + (otro.getRed() - c.getRed()) * t),
                (int) (c.getGreen() + (otro.getGreen() - c.getGreen()) * t),
                (int) (c.getBlue() + (otro.getBlue() - c.getBlue()) * t));
    }

    private static void persona(Graphics2D g, double s, double cx, double cy, double k) {
        double r = 0.13 * k;
        g.fill(new Ellipse2D.Double((cx - r) * s, (cy - r) * s, 2 * r * s, 2 * r * s));
        g.fill(new Arc2D.Double((cx - 0.25 * k) * s, (cy + 0.12 * k) * s, 0.5 * k * s, 0.7 * k * s, 0, 180, Arc2D.PIE));
    }

    public static Icon usuarios(int size, Color c) {
        return crear(size, c, (g, s, col) -> {
            g.setColor(mezcla(col, Color.WHITE, 0.25));
            persona(g, s, 0.2, 0.42, 0.8);
            persona(g, s, 0.8, 0.42, 0.8);
            g.setColor(col);
            persona(g, s, 0.5, 0.3, 1.1);
        });
    }

    public static Icon producto(int size, Color c) {
        return crear(size, c, (g, s, col) -> {
            g.setColor(mezcla(col, Color.WHITE, 0.45));
            g.fill(poly(s, .5, .08, .92, .3, .5, .52, .08, .3));
            g.setColor(col);
            g.fill(poly(s, .08, .3, .5, .52, .5, .94, .08, .72));
            g.setColor(mezcla(col, Color.BLACK, 0.3));
            g.fill(poly(s, .5, .52, .92, .3, .92, .72, .5, .94));
            g.setColor(Color.WHITE);
            g.draw(poly(s, .5, .08, .92, .3, .92, .72, .5, .94, .08, .72, .08, .3));
            ln(g, s, .08, .3, .5, .52);
            ln(g, s, .92, .3, .5, .52);
            ln(g, s, .5, .52, .5, .94);
        });
    }

    public static Icon salir(int size, Color c) {
        return crear(size, c, (g, s, col) -> {
            Path2D.Double p = new Path2D.Double();
            p.moveTo(.45 * s, .15 * s); p.lineTo(.15 * s, .15 * s);
            p.lineTo(.15 * s, .85 * s); p.lineTo(.45 * s, .85 * s);
            g.draw(p);
            ln(g, s, .35, .5, .88, .5);
            ln(g, s, .68, .3, .88, .5);
            ln(g, s, .68, .7, .88, .5);
        });
    }

    public static Icon mas(int size, Color c) {
        return crear(size, c, (g, s, col) -> {
            ln(g, s, .5, .15, .5, .85);
            ln(g, s, .15, .5, .85, .5);
        });
    }

    public static Icon editar(int size, Color c) {
        return crear(size, c, (g, s, col) -> {
            g.setStroke(new BasicStroke((float) (s / 5), BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND));
            ln(g, s, .45, .55, .78, .22);
            g.fill(poly(s, .14, .88, .22, .6, .4, .78));
        });
    }

    public static Icon eliminar(int size, Color c) {
        return crear(size, c, (g, s, col) -> {
            ln(g, s, .18, .25, .82, .25);
            Path2D.Double h = new Path2D.Double();
            h.moveTo(.4 * s, .25 * s); h.lineTo(.4 * s, .13 * s); h.lineTo(.6 * s, .13 * s); h.lineTo(.6 * s, .25 * s);
            g.draw(h);
            Path2D.Double b = new Path2D.Double();
            b.moveTo(.26 * s, .32 * s); b.lineTo(.32 * s, .88 * s); b.lineTo(.68 * s, .88 * s); b.lineTo(.74 * s, .32 * s);
            g.draw(b);
            ln(g, s, .45, .45, .45, .75);
            ln(g, s, .55, .45, .55, .75);
        });
    }

    public static Icon volver(int size, Color c) {
        return crear(size, c, (g, s, col) -> {
            ln(g, s, .88, .5, .12, .5);
            ln(g, s, .38, .24, .12, .5);
            ln(g, s, .38, .76, .12, .5);
        });
    }

    public static Icon guardar(int size, Color c) {
        return crear(size, c, (g, s, col) -> {
            g.draw(new RoundRectangle2D.Double(.15 * s, .15 * s, .7 * s, .7 * s, .12 * s, .12 * s));
            g.fill(new Rectangle2D.Double(.3 * s, .15 * s, .4 * s, .22 * s));
            g.draw(new Rectangle2D.Double(.3 * s, .55 * s, .4 * s, .3 * s));
        });
    }
}
