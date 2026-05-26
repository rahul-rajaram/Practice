package com.dev.string;

import java.util.Scanner;

public class Anagram
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st String : ");
        String str1 = sc.nextLine().toLowerCase();
        System.out.println("Enter 2nd String : ");
        String str2 = sc.nextLine().toLowerCase();
        sc.close();

        checkAnagram(str1,str2);

    }

    private static void checkAnagram(String str1, String str2) {
        if(str1.length()==str2.length()) {
            char [] c =  str1.toCharArray();
            for(int i=0;i<c.length;i++) {
                if(!str2.contains(String.valueOf(c[i]))) {
                    System.out.println("The given string is not an Anagram...");
                    break;
                }
               if(i==c.length-1) {
                    System.out.println("The given string is an Anagram...");
                }
            }
        }
        else {
            System.out.println("The given string is not an Anagram...");
        }
    }

}