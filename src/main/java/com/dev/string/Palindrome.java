package com.dev.string;

import java.util.Scanner;

public class Palindrome {

    public static void palindrome(String str) {
        StringBuilder sb   = new StringBuilder(str);
        String reversedStr = sb.reverse().toString();
        if(str.equals(reversedStr)) {
            System.out.println("The Given String "+str+" is Palindrome");
        }
        else {
            System.out.println("The Given String "+str+" is not Palindrome");
        }
    }

    public static void main(String[] args) {
        System.out.println("Enter a string : ");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        sc.close();
        palindrome(str);
    }
}