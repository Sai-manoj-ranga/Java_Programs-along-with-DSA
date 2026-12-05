package com.vcubeprograms;

import java.util.Arrays;

public class ConvertToWhole {

	public static void main(String[] args) {
		int[] arr= {46,43,67,89,78};
		for(int i=0;i<arr.length;i++) {
			int n=arr[i]%10;
			if(n<=5) {
				arr[i]=arr[i]-n;
			}
			else {
				arr[i]=arr[i]+(10-n);
			}
		}
		System.out.println(Arrays.toString(arr));
	}

}
