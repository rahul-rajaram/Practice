package com.dev.awt;

import java.awt.*;

public class CanvasPg2 extends Canvas {

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.red);
        g.drawLine(100, 50, 200, 50);
    }

    public static void main(String[] args) {
        Frame frame = new Frame();
        CanvasPg2 canvasPg2 = new CanvasPg2();
        frame.setVisible(true);
        frame.setSize(800, 600);
        frame.add(canvasPg2);
    }
}