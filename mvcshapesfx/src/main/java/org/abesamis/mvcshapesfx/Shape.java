package org.abesamis.mvcshapesfx;

import java.awt.*;

public interface Shape {
    Location getLocation();
    void setLocation(Location location);
    void draw(Graphics g);
}
