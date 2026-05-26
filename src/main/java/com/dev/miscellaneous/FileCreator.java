package com.dev.miscellaneous;


import java.io.*;

public class FileCreator {

    public static void main(String[] args) throws Exception {

        File f = new File("C:\\Users\\Rahul R\\Desktop\\Pictures_rithishroshini wedding");
        File[] file = f.listFiles();

        for (File f1 : file) {
            double d = (double) f1.length() / (1024 * 1024);
            if (d > 8) {
                System.out.println(d);
            }
        }
        BufferedInputStream read = new BufferedInputStream(new FileInputStream("D:\\Interview Prep\\Web Development\\CSE102-CheatSheetCSSLong.pdf"));
        System.out.println(read.read());
        read.close();

    }
}