package org.abesamis.mvcshapeimpl;

import org.abesamis.mvcshapesfx.Renderer;
import org.abesamis.mvcshapesfx.Shape;

import java.awt.*;

public class KirbyRenderer implements Renderer {

    private final CircleRenderer circleRenderer = new CircleRenderer();
    private final OvalRenderer ovalRenderer = new OvalRenderer();

    @Override
    public void draw(Object context, Shape shape) {
        Graphics g = (Graphics) context;
        Kirby kirby = (Kirby) shape;

        ovalRenderer.draw(g, kirby.getLeftArm());
        ovalRenderer.draw(g, kirby.getRightArm());
        ovalRenderer.draw(g, kirby.getLeftFoot());
        ovalRenderer.draw(g, kirby.getRightFoot());
        circleRenderer.draw(g, kirby.getBody());
        ovalRenderer.draw(g, kirby.getLeftEye());
        ovalRenderer.draw(g, kirby.getRightEye());
        ovalRenderer.draw(g, kirby.getLeftEyeColor());
        ovalRenderer.draw(g, kirby.getRightEyeColor());
        ovalRenderer.draw(g, kirby.getLeftEyeHighlight());
        ovalRenderer.draw(g, kirby.getRightEyeHighlight());
        ovalRenderer.draw(g, kirby.getLeftBlush());
        ovalRenderer.draw(g, kirby.getRightBlush());
        ovalRenderer.draw(g, kirby.getMouth());
        ovalRenderer.draw(g, kirby.getTongue());
    }
}

