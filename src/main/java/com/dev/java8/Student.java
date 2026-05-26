package com.dev.java8;

@FunctionalInterface
public interface Student
{
    int getAllMarks(int tamil,int eng,int maths,int science,int social);
    static void main() {
        System.out.println("Interface main method");
    }
    default int marks() {
        return 0;
    }

}