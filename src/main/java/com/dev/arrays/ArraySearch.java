package com.dev.arrays;

import java.util.Scanner;

public class ArraySearch
{

    public static void main (String[] args) throws Exception
    {
        Scanner sc  = new Scanner(System.in);
        String size = sc.nextLine();
        String elements = sc.nextLine();
        sc.close();

        System.out.println("size--->"+size);
        System.out.println("elements--->"+elements);
        String [] aSize     = size.split(" ");
        String [] aElements = elements.split(" ");

        for(int i=0;i<aSize.length;i++) {
            System.out.println(aSize[i]);
        }
        for(int i=0;i<aElements.length;i++) {
            System.out.println(aElements[i]);
        }

        int [] iElements = new int[Integer.parseInt(aSize[0])];

        for(int i=0;i<iElements.length;i++) {
            if(aElements[i]!=null) {
                iElements[i] = Integer.parseInt(aElements[i]);
            }
        }
        String output = "";
        for(int j=0;j<iElements.length;j++) {
            if(Integer.parseInt(aSize[1])==iElements[j]) {
                output = "YES";
            }
        }
        if(output.isEmpty()) {
            System.out.println("NO");
        }
        else {
            System.out.println("YES");
        }
    }
}