package org.abesamis.mvcshapeimpl;

import org.abesamis.mvcshapesfx.Renderer;
import org.abesamis.mvcshapesfx.Shape;

import java.awt.*;

public class CircleRenderer implements Renderer {

    @Override
    public void draw(Object context, Shape shape) {
        Graphics g = (Graphics) context;
        if (!(shape instanceof Circle circle)) return;

        int x = circle.getLocation().getX() - circle.getRadius();
        int y = circle.getLocation().getY() - circle.getRadius();
        int diameter = circle.getRadius() * 2;

        // Convert string fillColor to Color, fallback to black
        Color fill;
        if (circle.getFillColor() != null) {
            try {
                fill = Color.decode(circle.getFillColor()); // "#RRGGBB" to Color
            } catch (NumberFormatException e) {
                fill = Color.BLACK; // fallback if invalid
            }
        } else {
            fill = Color.BLACK;
        }

        g.setColor(fill);
        g.fillOval(x, y, diameter, diameter);

        g.setColor(Color.BLACK);
        g.drawOval(x, y, diameter, diameter);
    }
}
