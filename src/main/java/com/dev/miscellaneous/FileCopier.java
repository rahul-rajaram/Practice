package com.dev.miscellaneous;

import java.io.*;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Optional;

public class FileCopier {
    public static void main(String[] args) throws IOException {

        File f = new File("D:\\Movies\\");
        String [] s = f.list();
        System.out.println(Arrays.toString(s));
        Optional<String> fc = Optional.ofNullable(null);
        fc.orElse("Empty");
        System.exit(0);
//        f.createNewFile();
//        FileInputStream fi = new FileInputStream("D:\\Movies\\www.1TamilBlasters.foo - Amaran (2024)[Tamil - 720p HQ HDRip - x264 - AAC - 1.5GB].mkv");


        try (FileInputStream fi = new FileInputStream(f)) {
            FileOutputStream fo = new FileOutputStream("D:\\Movies\\"+ Calendar.getInstance().getTime()+".txt");
            System.out.println("File size : "+((double)fi.transferTo(fo)/(1024*1024*1024))+" GB copied");

        }
//        while(fi.read()!=-1) {
//            System.out.println(fi.read());
//            fo.write(fi.read());
//        }
//        fo.close();
//        fi.close();
//
//        BufferedInputStream  bi = new BufferedInputStream(new FileInputStream("D:\\Movies\\www.1TamilBlasters.foo - Amaran (2024)[Tamil - 720p HQ HDRip - x264 - AAC - 1.5GB].mkv"));
//        BufferedOutputStream bo = new BufferedOutputStream(new FileOutputStream("D:\\Movies\\Amaran(2024).mkv"));
//
//        System.out.println(bi.read());
//        while (bi.read()!=1) {
//            System.out.println(bi.read());
//            bo.write(bi.read());
//        }
//
//        bi.close();
//        bo.close();
    }
}