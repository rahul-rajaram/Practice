package com.dev.divisibilityLogic;

//For numbers 1 to 50, print the sum of divisors (excluding the number itself).
// If the sum is divisible by 7, print "Lucky", otherwise print the sum.
public class SumOfDivisiors {
    public static void main(String[] args) {
        for(int i=1;i<=50;i++) {
           int sum = sumofDiv(i);
           if(sum%7==0) {
               System.out.println("Lucky");
           }
           else {
               System.out.println(sum);
           }
        }
    }

    private static int sumofDiv(int i) {
        for(int j=0;j<=i;j++) {

        }

        return 0;
    }
}