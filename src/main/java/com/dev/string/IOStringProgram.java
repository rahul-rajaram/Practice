package com.dev.string;

import java.util.Scanner;

public class IOStringProgram {

    public static String appender(String str) {
        StringBuilder sb = new StringBuilder();
        int k;
        char[] arr = str.toCharArray();

        for (int i = 0; i < arr.length; i++) {
            if(i%2==0) {
                k=Integer.parseInt(String.valueOf(arr[i]));
                for(int j=0;j<k;j++) {
                    sb.append(arr[i+1]);
                }
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("Input : ");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        sc.close();

        System.out.println("Output : "+appender(str));
    }
}