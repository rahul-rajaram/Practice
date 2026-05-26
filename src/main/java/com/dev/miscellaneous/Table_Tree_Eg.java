package com.dev.miscellaneous;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;

public class Table_Tree_Eg {

    public static void main(String[] args) throws InterruptedException {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Age");

        model.addRow(new Object[]{1,"Aarthy","30"});
        model.addRow(new Object[]{2,"AnuSree","20"});

        JTable table = new JTable(model);

        JProgressBar progressBar = new JProgressBar();
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        Timer t = new Timer(150, e-> {
            if(progressBar.getValue()<=100){
                progressBar.setValue(progressBar.getValue()+1);
            }
        });
        t.start();
        JFrame frame = new JFrame();
        frame.setLayout(new FlowLayout());

        JScrollPane scrollPane = new JScrollPane(progressBar);
        frame.add(scrollPane);
        frame.setSize(400,400);
        frame.setVisible(true);
        Thread.sleep(20000);
        System.out.println("ProgressBar value...1...."+progressBar.getValue());

        if(progressBar.getValue()==100){
            System.out.println("ProgressBar value....2..."+progressBar.getValue());
            JDialog dialog = new JDialog(frame,true);
            dialog.setLocationRelativeTo(frame);
            JLabel jLabel = new JLabel("Loaded Successfully.....");
            JButton jb = new JButton("Ok");
            jb.addActionListener(ae->{
                dialog.dispose();
            });
            dialog.add(jLabel);
            dialog.add(jb);
        }

        System.out.println("ProgressBar value...3...."+progressBar.getValue());


        DefaultMutableTreeNode  root = new DefaultMutableTreeNode("root");
        DefaultMutableTreeNode  root2 = new DefaultMutableTreeNode("Child1");
        DefaultMutableTreeNode  root3 = new DefaultMutableTreeNode("child2");

        root.add(root2);
        root.add(root3);

        JTree tree = new JTree();





    }
}