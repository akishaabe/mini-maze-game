package org.abesamis.mvcshapeimpl;

import org.abesamis.mvcshapesfx.Mover;
import org.abesamis.mvcshapesfx.Shape;

public class CircleMover implements Mover {

    @Override
    public void move(Shape shape, int dx, int dy) {
        Circle circle = (Circle) shape;
        circle.getLocation().setX(circle.getLocation().getX()+dx);
        circle.getLocation().setY(circle.getLocation().getY()+dy);
    }
}
