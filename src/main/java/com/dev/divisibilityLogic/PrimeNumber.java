package com.dev.divisibilityLogic;

public class PrimeNumber {
    public static void main(String[] args) {

        for (int i=1;i<=100;i++)
        {
            boolean prime = isPrime(i);
        }
    }

    private static boolean isPrime(int i) {
        if(i==0 || i==1) {
            return false;
        }
        else if(i==2 || i==3) {
            return true;
        }
        else if(i%2==0) {
            return false;
        }
        else {
            for(int j=4;j<Math.sqrt(i);i=i+2){

            }
        }

        return false;
    }
}