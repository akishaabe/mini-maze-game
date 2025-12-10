package org.abesamis.mvcshapeimpl;

import org.abesamis.mvcshapesfx.Mover;
import org.abesamis.mvcshapesfx.Shape;

public class OvalMover implements Mover {
    @Override
    public void move(Shape shape, int dx, int dy) {
        Oval oval = (Oval) shape;
        oval.getLocation().setX(oval.getLocation().getX()+dx);
        oval.getLocation().setY(oval.getLocation().getY()+dy);
    }
}
