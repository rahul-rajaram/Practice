package com.dev.threads;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new Hello());
        Thread t2 = new Thread(new Bye());
        Thread.sleep(100);
        t1.start();
        t2.start();
    }
}