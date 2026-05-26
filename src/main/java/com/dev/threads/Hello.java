package com.dev.threads;

public class Hello implements Runnable {

    public void run(){
//        while(true) {
        for(int i=0;i<5;i++) {
            System.out.println("Hello....");
            try {
                Thread t = new Thread();
                t.start();
                Thread.sleep(10000);
                t.interrupt();

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
//        }
        }
    }

    public static void main(String[] args) {
        Hello hello = new Hello();
        hello.run();
    }
}
