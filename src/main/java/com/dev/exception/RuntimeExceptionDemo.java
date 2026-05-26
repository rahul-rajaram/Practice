package com.dev.exception;

import java.io.IOException;

public class RuntimeExceptionDemo {

    public static void main(String[] args) {

        //NullPointerException
//        String str = null;
//        System.out.println(str.length());

        //ArrayIndexOutofBoundsException
        int[] arr = {1, 2, 3};
        System.out.println(arr[5]);

        //ArithmeticException
        System.out.println(10/0);
    }
}
