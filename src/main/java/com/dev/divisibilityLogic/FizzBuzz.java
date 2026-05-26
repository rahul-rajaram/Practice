package com.dev.divisibilityLogic;


//The "FizzBuzz" problem is a classic exercise where, for numbers from 1 to 100, you print:
    //"Fizz" for numbers divisible by 3
    //"Buzz" for numbers divisible by 5
    //"FizzBuzz" for numbers divisible by both 3 and 5
    //The number itself if it's divisible by neither.

import java.awt.*;

public class FizzBuzz extends Container {
    public static void main(String[] args) {
        for(int i=1;i<=50;i++) {
            if(i%3==0 && i%5==0){
                System.out.println("Number "+i+" is --->FizzBuzz");
            }
            else if(i%3==0) {
                System.out.println("Number "+i+" is --->Fizz");
            }
            else if(i%5==0) {
                System.out.println("Number "+i+" is --->Buzz");
            }
            else {
                System.out.println("i-->"+i);
            }
        }
    }
}
