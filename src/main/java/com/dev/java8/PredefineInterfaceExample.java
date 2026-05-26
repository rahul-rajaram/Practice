package com.dev.java8;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

public class PredefineInterfaceExample extends PracticeMRef
{
    public static int versionID;
    public int versionID1 = 2026;

    public PredefineInterfaceExample ()
    {
        this(2020);
        System.out.println("versionID--->"+versionID1);
    }
    public PredefineInterfaceExample (int versionID)
    {
        this.versionID1 = versionID;
        System.out.println("versionID--->"+versionID);
    }

    @Override
    public int marks(int a,int b,int c,int d,int e) {
        int k = super.marks(1,2,3,4,5);
        System.out.println(versionID);
        System.out.println(this.versionID1);
        System.out.println(super.versionID1);
        return k;
    }



    public static void main(String[] args) {
        Function<Integer,String> f =  a -> a.toString().concat(" times done");
        System.out.println(f.apply(69));//Input

        BiFunction<Integer, String, String> bf = (x,y) -> x+y;
        System.out.println(bf.apply(69," times done"));

        Predicate<Integer> p = (x) -> (x+12)<=23;
        System.out.println(p.test(11));

        PredefineInterfaceExample pdf = new PredefineInterfaceExample();

        System.out.println(pdf.marks(1,2,3,4,5));
    }
}