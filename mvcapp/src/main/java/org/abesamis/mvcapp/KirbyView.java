package org.abesamis.mvcapp;

import org.abesamis.mvcshapeimpl.KirbyRenderer;
import org.abesamis.mvcshapesfx.Shape;
import org.abesamis.mvcshapesfx.Renderer;

import javax.swing.*;
import java.awt.*;

public class KirbyView extends JFrame {
    private Shape kirby;
    private final Renderer renderer = new KirbyRenderer();

    public void init(Shape kirby) {
        this.kirby = kirby;
    }

    public void initUI() {
        setLayout(null);
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);  // Clears the frame
        if (kirby != null) {
            renderer.draw(g, kirby);
        }
    }
}
