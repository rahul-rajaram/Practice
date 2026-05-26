package com.dev.miscellaneous;

import java.util.*;

public class DuplicateRemover
{
    static int age=26 ,rollNo = 42;

    public static void main(String[] args) {
        System.out.println(age);
        System.out.println(rollNo);
        System.exit(0);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the data : ");
        String data = sc.nextLine().trim();
        System.out.println("non-duplicate Charaters------->"+removeDuplicates(data));
     }

    private static String removeDuplicates(String str) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            boolean isDuplicate = false;
                for (int j = 0; j < str.length(); j++) {
                  if (i != j && str.charAt(i) == str.charAt(j)) {
                    isDuplicate = true;
                    break;
                  }
                }
            if (!isDuplicate) {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }
}