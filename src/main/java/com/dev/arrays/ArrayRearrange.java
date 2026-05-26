package com.dev.arrays;

import java.util.Arrays;

public class ArrayRearrange {

    public static void main(String[] args) {
        int [] nums = {1,2,4,9,5,3,8,7,10,12,14};
        System.out.println("Input array  : "+ Arrays.toString(nums));
        System.out.println("Output array : "+rearrange(nums));;
    }

    private static String rearrange(int[] nums) {
        int [] arr = new int[nums.length];
        Arrays.sort(nums);
        int l=1;
        int s=0;

        for(int i=0;i<nums.length;i++) {
            if(i%2!=0) {
                arr[i]= nums[l+arr.length/2];
                l++;
            }
            else {
                arr[i] = nums[s];
                s++;
            }
            if(l==nums.length-1) {
                break;
            }
        }
        return Arrays.toString(arr);
    }
}