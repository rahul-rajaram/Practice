package com.dev.practice;

public class ThreadDemo implements Runnable {

    public void run() {
        System.out.println("Thread is running");
    }

    public static void main(String[] args) {
        ThreadDemo t1 = new ThreadDemo();
        t1.run();
    }
}