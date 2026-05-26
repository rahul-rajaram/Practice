package com.dev.arrays;

import java.util.Arrays;
import java.util.WeakHashMap;
import java.util.function.BiConsumer;

public class insertionSort {

    public static void main(String[] args) {

        int [] arr = {1,7,5,4,5,3,7};

        for (int i = 1; i < arr.length; i++) {
            int k = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j]  > k) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = k;
            WeakHashMap<Integer, Integer> map = new WeakHashMap<>();
        }

        System.out.println(Arrays.toString(arr));
    }
}