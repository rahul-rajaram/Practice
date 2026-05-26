package com.dev.miscellaneous;

public class PrimeChecker {

    public static void main(String[] args) {
        int n = 17;
        System.out.println("number "+n+"---->"+isPrime(n));
    }
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        System.out.println(Math.sqrt(n));

        if(n==2 || n==3) {
            return true;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            System.out.println("-------------------------");
            System.out.println(n+" is divided by "+i);
            if (n % i == 0) {
                return false;
            }
        }
        System.out.println("-------------------------");
        return true;
    }
}
