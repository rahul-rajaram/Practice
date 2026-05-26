package com.dev.arrays;

import java.util.Arrays;

public class ArraySort
{
    public static int [] sort (int[] a, int[] b)
    {
        String merge   = Arrays.toString(a).replace("[","").replace("]","") + ", " + Arrays.toString(b).replace("[","").replace("]","");
        String [] sArr = merge.split(",");
        int [] iArr    = new int[sArr.length];

        for(int i=0;i<sArr.length;i++) {
            iArr[i] = Integer.parseInt(sArr[i].trim());
        }
        Arrays.sort(iArr);

        return iArr;
    }

    public static void main(String[] args) {
        int [] a = {1,5,6,7,8,10};
        int [] b = {2,4,9};
        int [] sorted_arr =  sort(a,b);

        System.out.println(Arrays.toString(sorted_arr));

    }
}