package com.dev.awt;

import java.awt.*;

public class CanvasPgm extends Canvas {

    public void paint(Graphics g) {

        // Drawing lines
//        g.setColor(Color.red);
//        g.drawLine(50, 50, 200, 50);

        // Rectangle
//        g.setColor(Color.blue);
//        g.drawRect(50, 80, 150, 80);
//        g.setColor(Color.green);
//        g.fillRect(220, 80, 150, 80);

        // Oval
//        g.setColor(Color.green);
//        g.drawOval(50, 180, 100, 100);
//        g.fillOval(170, 180, 100, 100);


        // Round Rectangle
//        g.setColor(Color.magenta);
//        g.drawRoundRect(300, 180, 120, 80, 20, 20);
//        g.fillRoundRect(300, 180, 120, 80, 20, 20);

        // Text with font
//        g.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 22));
//        g.setColor(Color.black);
//        g.drawString("AWT Graphics Demo", 50, 330);
    }

    public static void main(String[] args) {
        Frame frame = new Frame();
        frame.setSize(1000, 800);
        CanvasPgm pgm = new CanvasPgm();
        frame.add(pgm);
        frame.setVisible(true);
    }
}