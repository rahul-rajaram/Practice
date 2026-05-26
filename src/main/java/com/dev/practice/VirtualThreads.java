package com.dev.practice;

import java.util.concurrent.*;

public class VirtualThreads {
       public static void main(String[] args) {
           System.out.println("running main");
           ExecutorService executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
           executor.execute(()->{
             for(int i=0;i<100;i++)
             {

             }
           });
       }
}