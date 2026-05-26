package com.dev.awt;

import java.awt.*;
import java.awt.event.ActionListener;

public class ComponentPgm
{
    public static void main(String[] args) {
        Frame frame = new Frame();
        frame.setSize(800,600);

        //Label
//        Label label1 = new Label();
//        label1.setText("UserName : ");
//        frame.add(label1);

        //Button
//        Button button1 = new Button("Login");
        FlowLayout flowLayout = new FlowLayout();
        frame.setLayout(flowLayout);
//        Button button2 = new Button("SignUp");
//        frame.add(button1);
//        frame.add(button2);

        //TextField
//        TextField textField = new TextField(20);
//        TextField textField = new TextField();
//        textField.setColumns(10);
//        textField.getText();
//        frame.add(textField);

        //TextArea
//        TextArea textArea = new TextArea(5, 30);
//        frame.add(textArea);

        //Checkbox
//        Checkbox checkbox1 = new Checkbox("Java");
//        Checkbox checkbox2 = new Checkbox("Python");
//        frame.add(checkbox1);
//        frame.add(checkbox2);

        //CheckboxGroup
//        CheckboxGroup genderGroup = new CheckboxGroup();
//        Checkbox male = new Checkbox("Male", genderGroup,true);
//        Checkbox female = new Checkbox("Female", genderGroup, false);
//        frame.add(male);
//        frame.add(female);

        //Choice
//        Choice choice = new Choice();
//        choice.add("Breakfast");
//        choice.add("Lunch");
//        choice.add("Dinner");
//        frame.add(choice);

        //List
        List ls = new List(5, false);
        ls.add("On Duty");
        ls.add("Present");
        ls.add("Absent");
        ls.add("Biometrics");
        ls.add("Iris");
        frame.add(ls);

        //SCROLLBAR
//        Scrollbar scrollbar = new Scrollbar(Scrollbar.HORIZONTAL);
//        scrollbar.setOrientation(Scrollbar.HORIZONTAL);
//        frame.add(scrollbar);

//        frame.setLayout(new FlowLayout());
        frame.setVisible(true);
    }
}