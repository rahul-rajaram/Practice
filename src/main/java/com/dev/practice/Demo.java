package com.dev.practice;

public class Demo {
    static int a=100;

    public static void main(String[] args) {
        Demo d=new Demo();
        d.a=1000;
        System.out.println(a);

        Demo d1=new Demo();
        d1.a=2000;
        System.out.println(a);
    }
}