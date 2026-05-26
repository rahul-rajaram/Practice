package com.dev.miscellaneous;

import java.io.*;

public class FileSizeChecker implements Runnable
{
    private FileSizeChecker checker;

    public void run() {
        System.out.println("Running.......");
        System.out.println(Thread.currentThread().getName());
    }

    public String classify() {

        return Thread.currentThread().getName();
    }

    public static void main(String[] args) throws Exception {
        File f            = new File("C:\\Users\\Rahul R\\Downloads\\IEEE Xplore Reference Download 2024.8.19.11.16.55.txt");
        BufferedReader br = new BufferedReader(new FileReader(f));
          int i=0;
        String line = br.readLine();
        while (line!=null) {
            line = br.readLine();
            i++;
        }
        System.out.println("Total char-->"+i);

//        Thread t1 = new Thread(()-> System.out.println(" Thread Running...1."));
        FileSizeChecker  checker = new FileSizeChecker();
        Thread t1 = new Thread(checker);
        Thread t2 = new Thread(()-> System.out.println(" Thread Running...2."));
        Thread t3 = new Thread(()-> System.out.println(" Thread Running...3."));
        t1.start();
        t2.start();
        t3.start();
        t1.setPriority(7);
        t2.setPriority(4);
        t3.setPriority(10);
    }
}