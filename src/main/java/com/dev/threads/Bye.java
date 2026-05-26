package com.dev.threads;

public class Bye implements Runnable {
    @Override
    public void run() {
        for(int i=0;i<50;i++) {
            System.out.println("Bye...."+(i+1));
        }
    }

}
