package com.vcubeprograms;

import java.util.Arrays;
import java.util.Scanner;

public class RotateArrayFromLefttoRight {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]= {1,2,3,4,5,6,7,8,9,10};
		System.out.println("Before rotation: "+Arrays.toString(arr));
		System.out.println("Enter the number of rotations");
		int n=sc.nextInt();
		rotateArray(arr,n);
		System.out.println("After rotations: "+Arrays.toString(arr));
		sc.close();
	}

	static void rotateArray(int[] arr, int n) {
		n=n%arr.length;
		int start=0;
		int end=arr.length-1;
		reverseArray(arr,start,end); //5 4 3 2 1
		reverseArray(arr,start,n); //3 4 5 2 1
		reverseArray(arr,n+1,end);
	}

	static void reverseArray(int[] arr, int start, int end) {
		int temp=0;
		while(start<end) {
			temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
	}

}
