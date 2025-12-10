package org.abesamis.publishingcontroller;

import org.abesamis.pssfx.Message;
import org.abesamis.pssfx.Messenger;
import org.abesamis.pssimpl.MessengerImpl;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class KirbyController extends JFrame implements ActionListener {
    String subscriberName = "kirbyview";
    JButton btnRight = new JButton("Right");
    JButton btnLeft = new JButton("Left");
    JButton btnUp = new JButton("Up");
    JButton btnDown= new JButton("Down");
    JButton btnFaster= new JButton("Faster");
    JButton btnSlower= new JButton("Slower");


    Messenger messenger;

    public void init() {
        try {
            messenger = new MessengerImpl();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }


    public void initUI() {

        setTitle("Kirby Controller 🎮");

        btnRight.setBounds(200,120,100,100);
        btnLeft.setBounds(10,120,100,100);
        btnUp.setBounds(100,10,100,100);
        btnFaster.setBounds(350,100,100,100);
        btnDown.setBounds(100,230,100,100);
        btnFaster.setBounds(350,120,100,100);
        btnSlower.setBounds(350,230,100,100);

        add(btnRight);
        add(btnLeft);
        add(btnUp);
        add(btnDown);
        add(btnFaster);
        add(btnSlower);

        btnRight.addActionListener(this);
        btnLeft.addActionListener(this);
        btnUp.addActionListener(this);
        btnDown.addActionListener(this);
        btnFaster.addActionListener(this);
        btnSlower.addActionListener(this);

        setLayout(null);
        setVisible(true);
        setBounds(500,10,500,500);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            Message message = new Message();
            message.setTopic(subscriberName);
            if(e.getSource() == btnRight)
            {
                message.setPayload("Right");
                messenger.publish(message);
            }
            else if(e.getSource() == btnLeft)
            {
                message.setPayload("Left");
                messenger.publish(message);
            }
            else if(e.getSource() == btnUp)
            {
                message.setPayload("Up");
                messenger.publish(message);
            }
            else if(e.getSource() == btnDown)
            {
                message.setPayload("Down");
                messenger.publish(message);
            }
            else if(e.getSource() == btnFaster)
            {
                message.setPayload("Faster");
                messenger.publish(message);
            }
            else if(e.getSource() == btnSlower)
            {
                message.setPayload("Slower");
                messenger.publish(message);
            }
        } catch (Exception e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
    }
}


