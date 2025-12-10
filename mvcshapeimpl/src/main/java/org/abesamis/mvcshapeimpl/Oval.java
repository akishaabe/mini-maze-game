package org.abesamis.mvcshapeimpl;

import lombok.Data;
import org.abesamis.mvcshapesfx.Location;
import org.abesamis.mvcshapesfx.MyShape;

import java.awt.*;

@Data
public class Oval extends MyShape {
    private Location location;
    private int width;
    private int height;

    public Oval() {
    }

    public Oval(Location location, int width, int height) {
        this.location = location;
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(Graphics g) {
        if (getLocation() != null) {
            int x = getLocation().getX() - width / 2;
            int y = getLocation().getY() - height / 2;

            Graphics2D g2 = (Graphics2D) g;
            Stroke oldStroke = g2.getStroke();

            // Fill
            g2.setColor(parseColor(getFillColor()));
            g2.fillOval(x, y, width, height);

            // Outline
            g2.setColor(parseColor(getStrokeColor()));
            g2.setStroke(new BasicStroke(width < 20 || height < 20 ? 1 : 2));
            g2.drawOval(x, y, width, height);

            g2.setStroke(oldStroke);
        }
    }

    public int getWidth() { return width; }
    public void setWidth(int width) { this.width = width; }

    public int getHeight() { return height; }
    public void setHeight(int height) { this.height = height; }
}
