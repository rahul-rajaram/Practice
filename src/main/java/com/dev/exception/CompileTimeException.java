package com.dev.exception;

import java.io.File;
import java.io.IOException;

public class CompileTimeException {

    public static void main(String[] args) throws IOException {
//        try {
            File f = new File("D://test.txt");
            f.createNewFile();
//        }
//        catch (IOException e) {
//            System.out.println("Exception Occured.......");
//        }
    }
}