package com.dev.awt;

import java.awt.*;
import java.awt.event.*;

public class LayoutEg
{
    public static void main(String[] args) {

        Frame frame = new Frame();
        frame.setSize(600,400);

        //FLOW LAYOUT-------------------------------------
//        frame.setLayout(new FlowLayout());
//        frame.add(new Label("UserName : "));
//        frame.add(new TextField(20));
//        frame.add(new Button("Login"));

        //BORDER LAYOUT--------------------------------------------
        frame.setLayout(new BorderLayout());
//        frame.add(new Label("UserName : "), BorderLayout.WEST);
//        frame.add(new Label("Password : "), BorderLayout.CENTER);

//        Button button = new Button("NORTH BUTTON");
//        frame.add(button,BorderLayout.NORTH);
//
//        Button button1 = new Button("SOUTH BUTTON");
//        frame.add(button1,BorderLayout.SOUTH);
//
//        Button button2 = new Button("WEST BUTTON");
//        frame.add(button2,BorderLayout.WEST);
//
//        Button button3 = new Button("EAST BUTTON");
//        frame.add(button3, BorderLayout.EAST);

        //GRID LAYOUT
//        frame.setLayout(new GridLayout(3,3));
//        Button login1 = new  Button("Login1");
//        frame.add(login1);
//        Button login2 = new  Button("Login2");
//        frame.add(login2);
//        Button login3 = new  Button("Login3");
//        frame.add(login3);
//        Button login4 = new  Button("Login4");
//        frame.add(login4);
//        Button login5 = new  Button("Login5");
//        frame.add(login5);
//        Button login6 = new  Button("Login6");
//        frame.add(login6);
//        Button login7 = new  Button("Login7");
//        frame.add(login7);
//        Button login8 = new  Button("Login8");
//        frame.add(login8);



        frame.setVisible(true);
    }
}