package org.abesamis.mvcshapeimpl;

import org.abesamis.mvcshapesfx.Mover;
import org.abesamis.mvcshapesfx.Shape;

public class KirbyMover implements Mover {
    @Override
    public void move(Shape shape, int dx, int dy) {
        Kirby kirby = (Kirby) shape;

        CircleMover circleMover = new CircleMover();
        OvalMover ovalMover = new OvalMover();

        // Body
        circleMover.move(kirby.getBody(), dx, dy);

        // Feet
        ovalMover.move(kirby.getLeftFoot(), dx, dy);
        ovalMover.move(kirby.getRightFoot(), dx, dy);

        // Arms
        ovalMover.move(kirby.getLeftArm(), dx, dy);
        ovalMover.move(kirby.getRightArm(), dx, dy);

        // Eyes
        ovalMover.move(kirby.getLeftEye(), dx, dy);
        ovalMover.move(kirby.getRightEye(), dx, dy);

        // Eye color
        ovalMover.move(kirby.getLeftEyeColor(), dx, dy);
        ovalMover.move(kirby.getRightEyeColor(), dx, dy);

        // Eye highlights
        ovalMover.move(kirby.getLeftEyeHighlight(), dx, dy);
        ovalMover.move(kirby.getRightEyeHighlight(), dx, dy);

        // Blush
        ovalMover.move(kirby.getLeftBlush(), dx, dy);
        ovalMover.move(kirby.getRightBlush(), dx, dy);

        // Mouth + Tongue
        ovalMover.move(kirby.getMouth(), dx, dy);
        ovalMover.move(kirby.getTongue(), dx, dy);
    }
}
