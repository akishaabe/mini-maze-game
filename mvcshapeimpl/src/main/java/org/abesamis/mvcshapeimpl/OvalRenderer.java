package org.abesamis.mvcshapeimpl;

import org.abesamis.mvcshapesfx.Renderer;
import org.abesamis.mvcshapesfx.Shape;

import java.awt.*;

public class OvalRenderer implements Renderer {

    @Override
    public void draw(Object context, Shape shape) {
        Graphics g = (Graphics) context;
        if (!(shape instanceof Oval oval)) return;

        int x = oval.getLocation().getX() - oval.getWidth() / 2;
        int y = oval.getLocation().getY() - oval.getHeight() / 2;

        Color fill;
        if (oval.getFillColor() != null) {
            try {
                fill = Color.decode(oval.getFillColor()); // converts "#RRGGBB" to Color
            } catch (NumberFormatException e) {
                fill = Color.BLACK; // fallback if string is invalid
            }
        } else {
            fill = Color.BLACK;
        }

        g.setColor(fill);
        g.fillOval(x, y, oval.getWidth(), oval.getHeight());

        g.setColor(Color.BLACK);
        g.drawOval(x, y, oval.getWidth(), oval.getHeight());
    }
}
