package com.vcubeprograms;


import java.util.Arrays;

public class ReverseObjectArray {
    static void reverse(Object[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            Object temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }

        // Reverse nested arrays using recursion
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] instanceof Object[]) {
                reverse((Object[]) arr[i]);
            }
        }
    }

    public static void main(String[] args) {

        Object arr[] = {
            10,
            new Object[]{10, 20, 30},
            20,
            new Object[]{70, 50, 40},
            70
        };

        System.out.println("Before Reversing:");
        for(int i=0;i<arr.length;i++) {
        	System.out.println((Object[]) arr[i]);
        }

        reverse(arr);

        System.out.println("After Reversing:");
        System.out.println(arr.toString());
    }
}
