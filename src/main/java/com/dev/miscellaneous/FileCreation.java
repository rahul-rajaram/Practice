package com.dev.miscellaneous;

import java.util.*;

public class FileCreation {

    public static void addFile(List<String> list,String FileName) {

        if(list.contains(FileName)){
            throw new FileAlreadyExists("File Already Exists");
        }
        else {
            list.add(FileName);
            System.out.println("File Added Successfully...");
        }
    }

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Movies");
        list.add("Pictures");
        list.add("Documents");
        list.add("Music");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name of the file : ");
        String FileName =  sc.nextLine().trim();
        addFile(list,FileName);
    }
}