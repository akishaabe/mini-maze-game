package org.abesamis.mvcshapesfx;

import java.awt.*;

public class MyShape implements Shape {

    private Location location;
    private String fillColor;   // always String
    private String strokeColor; // always String

    @Override
    public Location getLocation() {
        return location;
    }

    @Override
    public void setLocation(Location location) {
        this.location = location;
    }

    public String getFillColor() {
        return fillColor;
    }

    public void setFillColor(String fillColor) {
        this.fillColor = fillColor;
    }

    public String getStrokeColor() {
        return strokeColor;
    }

    public void setStrokeColor(String strokeColor) {
        this.strokeColor = strokeColor;
    }

    // Helper: Convert string → java.awt.Color
    protected Color parseColor(String colorStr) {
        if (colorStr == null) return Color.BLACK;

        try {
            if (colorStr.startsWith("#")) {
                return Color.decode(colorStr); // hex like "#FFC0CB"
            }
            switch (colorStr.toLowerCase()) {
                case "pink": return Color.PINK;
                case "red": return Color.RED;
                case "blue": return Color.BLUE;
                case "black": return Color.BLACK;
                case "white": return Color.WHITE;
                case "yellow": return Color.YELLOW;
                case "green": return Color.GREEN;
                default: return Color.BLACK;
            }
        } catch (Exception e) {
            return Color.BLACK;
        }
    }

    @Override
    public void draw(Graphics g) {
    }
}
