package org.abesamis.mvcshapeimpl;

import org.abesamis.mvcshapesfx.MyShape;

import java.awt.*;

public class Circle extends MyShape {
    private int radius;

    @Override
    public void draw(Graphics g) {
        if (getLocation() != null) {
            int centerX = getLocation().getX();
            int centerY = getLocation().getY();

            int diameter = radius * 2;
            int topLeftX = centerX - radius;
            int topLeftY = centerY - radius;

            Graphics2D g2 = (Graphics2D) g;
            Stroke oldStroke = g2.getStroke();

            // Fill
            g2.setColor(parseColor(getFillColor()));
            g2.fillOval(topLeftX, topLeftY, diameter, diameter);

            // Outline
            g2.setColor(parseColor(getStrokeColor()));
            g2.setStroke(new BasicStroke(radius < 20 ? 1 : 2));
            g2.drawOval(topLeftX, topLeftY, diameter, diameter);

            g2.setStroke(oldStroke);
        }
    }

    public int getRadius() {
        return radius;
    }
    public void setRadius(int radius) {
        this.radius = radius;
    }
}
