package com.dev.arrays;

public class ArraysException {

    public static void main(String[] args) throws InterruptedException {
       Thread t = new Thread();
       t.start();
       Thread.sleep(1000);
       t.interrupt();
    }
}