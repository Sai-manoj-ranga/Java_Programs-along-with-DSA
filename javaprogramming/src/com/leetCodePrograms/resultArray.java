package com.leetCodePrograms;

import java.util.Arrays;

public class resultArray {
	public static int[] resultArray(int[] arr) {
		int a1[]=new int[arr.length];
		int a2[]=new int[arr.length];
		int c1=0; //count of first array
		int c2=0; //count of 2nd array
		a1[c1++]=arr[0]; //Assign value
		a2[c2++]=arr[1]; //Assign value
		for(int i=2;i<arr.length;i++) {
			if(a1[c1-1]>a2[c2-1]) {
				a1[c1++]=arr[i];
			}
			else {
				a2[c2++]=arr[i];
			}
		}
		int res[]=new int[arr.length];
		for(int i=0;i<c1;i++) {
			res[i]=a1[i];
		}
		for(int i=0;i<c2;i++) { 
			res[c1+i]=a2[i];
		}
		return res;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {5,4,3,8};
		int[] resa=resultArray(arr);
		System.out.println(Arrays.toString(resa));
	}
}
