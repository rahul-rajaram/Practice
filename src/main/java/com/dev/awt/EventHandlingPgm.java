package com.dev.awt;

import java.awt.*;
import java.awt.event.*;

public class EventHandlingPgm {

    public EventHandlingPgm() {

    }

    public static void main(String[] args) {


        Frame frame = new Frame();
        frame.setSize(400,400);
        frame.setVisible(true);

        KeyListener keyListener = new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                System.out.println("key pressed..."+e.getKeyChar());
            }
            public void keyTyped(KeyEvent e) {
                System.out.println("key typed.....");
            }
        };
        ItemListener itemListener = il -> {
            System.out.println("Item State changed...");
        };

        Checkbox b = new Checkbox("Male");
        b.addItemListener(itemListener);

        frame.add(b);
//        frame.addKeyListener(keyListener);
    }
}