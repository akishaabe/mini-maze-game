package org.abesamis.mvcshapeimpl;

import lombok.Data;
import org.abesamis.mvcshapesfx.Location;
import org.abesamis.mvcshapesfx.MyShape;

import java.awt.*;

@Data
public class Kirby extends MyShape {
    private Location location;

    private Circle body;
    private Oval leftFoot;
    private Oval rightFoot;
    private Oval leftArm;
    private Oval rightArm;
    private Oval leftEye;
    private Oval rightEye;
    private Oval leftEyeHighlight;
    private Oval rightEyeHighlight;
    private Oval leftEyeColor;
    private Oval rightEyeColor;
    private Oval leftBlush;
    private Oval rightBlush;
    private Oval mouth;
    private Oval tongue;

    public void setBodyColor(String color) {
        if (body != null) body.setFillColor(color);
    }

    public void setFeetColor(String color) {
        if (leftFoot != null) leftFoot.setFillColor(color);
        if (rightFoot != null) rightFoot.setFillColor(color);
    }


    public void draw(Graphics g) {
        if (body != null) body.draw(g);
        if (leftFoot != null) leftFoot.draw(g);
        if (rightFoot != null) rightFoot.draw(g);
        if (leftArm != null) leftArm.draw(g);
        if (rightArm != null) rightArm.draw(g);
        if (leftEye != null) leftEye.draw(g);
        if (rightEye != null) rightEye.draw(g);
        if (leftEyeColor != null) leftEyeColor.draw(g);
        if (rightEyeColor != null) rightEyeColor.draw(g);
        if (leftEyeHighlight != null) leftEyeHighlight.draw(g);
        if (rightEyeHighlight != null) rightEyeHighlight.draw(g);
        if (leftBlush != null) leftBlush.draw(g);
        if (rightBlush != null) rightBlush.draw(g);
        if (mouth != null) mouth.draw(g);
        if (tongue != null) tongue.draw(g);
    }
}
