package com.dev.exception;

public class RunTimeExceptionHandling {

    public static void main(String[] args) {

        //NullPointerException
//        try{
//            String str = null;
//            System.out.println(str.length());
//        }
//        catch (NullPointerException e){
//            System.out.println("Null pointer Exception Handled.....");
////            System.exit(0);
//        }
//        finally {
//            System.out.println("NullPointerException thrown.......");
//            System.out.println();
//        }

        //ArrayIndexOutOfBoundsException
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("ArrayIndexOutOfBoundsException thrown.......");
            System.out.println();
        }

        //ArithmeticException
        try {
            System.out.println(10/0);
        }
        catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Arithmetic Exception thrown.......");
            System.out.println();
        }

    }
}