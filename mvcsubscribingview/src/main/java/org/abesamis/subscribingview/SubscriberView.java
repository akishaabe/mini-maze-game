package org.abesamis.subscribingview;

import org.abesamis.mvcshapeimpl.KirbyMazePanel;
import org.abesamis.mvcshapeimpl.KirbyMover;
import org.abesamis.mvcshapeimpl.KirbyRenderer;
import org.abesamis.mvcshapesfx.*;
import org.abesamis.mvcshapesfx.Renderer;
import org.abesamis.mvcshapesfx.MyShape;
import org.abesamis.pssfx.Message;
import org.abesamis.pssfx.Messenger;
import org.abesamis.pssfx.Subscriber;
import org.abesamis.pssimpl.MessengerImpl;

import java.awt.*;
import javax.swing.*;

public class SubscriberView  extends JFrame implements Subscriber {
    Messenger messenger;
    String subscriberName;
    MyShape kirby;
    Mover mover;
    int speed = 10;
    Renderer renderer = new KirbyRenderer();
    KirbyMazePanel canvas;
    JPanel kirbyLayer;

    void init(MyShape kirby) {
        this.subscriberName = "kirbyview";
        this.kirby = kirby;
        mover = new KirbyMover();
        try {
            messenger = new MessengerImpl();
            messenger.subscribe(this, getSubscriberName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setTitle("Kirby Maze");

        // Maze panel (background only)
        KirbyMazePanel mazePanel = new KirbyMazePanel();
        mazePanel.setPreferredSize(new Dimension(
                mazePanel.getMazeWidth() * mazePanel.getTileSize(),
                mazePanel.getMazeHeight() * mazePanel.getTileSize()
        ));

// Original canvas for Kirby
        kirbyLayer = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (kirby != null) {
                    renderer.draw(g, kirby); // Kirby drawn using XML coordinates
                }
            }
        };
        kirbyLayer.setOpaque(false); // make transparent so maze shows behind
        mazePanel.setLayout(new BorderLayout());
        mazePanel.add(kirbyLayer, BorderLayout.CENTER);

        add(mazePanel);

        pack(); // sizes JFrame to fit maze panel
        setResizable(false); // prevent resizing
        setLocationRelativeTo(null); // center window
        setVisible(true);
    }



    @Override
    public String getSubscriberName() {
        return subscriberName;
    }
    @Override
    public void receive(Message message) {
        String str = (String)message.getPayload();

        Location changedLocation = new Location();
        if(str.equals("Right"))
        {
            changedLocation.setX(speed);
            changedLocation.setY(0);
            mover.move(kirby, changedLocation.getX(), changedLocation.getY());
            repaint();
        }
        else if(str.equals("Left"))
        {
            changedLocation.setX(-speed);
            changedLocation.setY(0);
            mover.move(kirby, changedLocation.getX(), changedLocation.getY());
            repaint();
        }
        else if(str.equals("Up"))
        {
            changedLocation.setX(0);
            changedLocation.setY(-speed);
            mover.move(kirby, changedLocation.getX(), changedLocation.getY());
            repaint();
        }
        else if(str.equals("Down"))
        {
            changedLocation.setX(0);
            changedLocation.setY(speed);
            mover.move(kirby, changedLocation.getX(), changedLocation.getY());
            repaint();
        }
        else if(str.equals("Faster"))
        {
            speed = speed + 10;
        }
        else if(str.equals("Slower"))
        {
            speed = speed - 10;
        }
        mover.move(kirby, changedLocation.getX(), changedLocation.getY());
        kirbyLayer.repaint();
    }
    @Override
    public void receive(String[] topics) {
        // TODO Auto-generated method stub

    }
}
