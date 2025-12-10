package org.abesamis.mvcapp;

import org.abesamis.mvcshapeimpl.KirbyMover;
import org.abesamis.mvcshapesfx.Mover;
import org.abesamis.mvcshapesfx.Shape;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class KirbyController extends JFrame implements ActionListener {
    private KirbyView kirbyView;
    private Shape kirby;
    private final Mover mover = new KirbyMover();

    private final JButton btnRight = new JButton("Right");
    private final JButton btnLeft = new JButton("Left");
    private final JButton btnUp = new JButton("Up");
    private final JButton btnDown = new JButton("Down");

    public void init(Shape kirby, KirbyView kirbyView) {
        this.kirby = kirby;
        this.kirbyView = kirbyView;
    }

    public void initUI() {

        // Position buttons
        btnRight.setBounds(200, 100, 100, 100);
        btnLeft.setBounds(10, 100, 100, 100);
        btnUp.setBounds(100, 10, 100, 100);
        btnDown.setBounds(100, 200, 100, 100);

        // Add buttons to JFrame
        add(btnRight);
        add(btnLeft);
        add(btnUp);
        add(btnDown);

        // Add action listeners
        btnRight.addActionListener(this);
        btnLeft.addActionListener(this);
        btnUp.addActionListener(this);
        btnDown.addActionListener(this);

        // JFrame settings
        setLayout(null);
        setBounds(500, 10, 500, 500);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int dx = 0, dy = 0;

        if (e.getSource() == btnRight) dx = 10;
        else if (e.getSource() == btnLeft) dx = -10;
        else if (e.getSource() == btnUp) dy = -10;
        else if (e.getSource() == btnDown) dy = 10;

        // Move Kirby and repaint view
        mover.move(kirby, dx, dy);
        kirbyView.repaint();
    }
}
