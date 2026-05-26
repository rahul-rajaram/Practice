package com.dev.divisibilityLogic;

public class MultiNumbers {

    public static void main(String[] args) {
        for (int i=1;i<=100;i++)
        {
            System.out.println("i------------>"+i);
            String result = "";
            if(i%2==0)
                result = "Foo";
            if (i%3==0)
                result = result+"Bar";
            if (i%5==0)
                result = result+"Baz";

            if(result.isEmpty())
                System.out.println("Empty");
            else
                System.out.println("Result: "+result);
            System.out.println("----------------------------------------");
        }
    }
}