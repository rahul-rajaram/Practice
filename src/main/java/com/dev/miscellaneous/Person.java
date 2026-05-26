package com.dev.miscellaneous;

public class Person {
    static String name = "Rahul";
    static int age = 25;

    public static void displayName() {
        System.out.println("The name of the person is: " + name);
    }
    public static void displayAge() {
        System.out.println("The age of the person is: " + age);
    }

    public static void main(String[] args) {
        displayAge();
        displayName();
    }
}