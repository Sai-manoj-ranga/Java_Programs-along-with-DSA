package com.vcubeprograms;

public class Second_Max {

	public static void main(String[] args) {
		int arr[]= {99,9,999,23,1111,234};
		int max=Integer.MIN_VALUE;
		int smax=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				smax=max;
				max=arr[i];
			}
			else if(arr[i]>smax&&arr[i]<max) {
				smax=arr[i];
			}
		}
		System.out.println("Maximum value: "+max);
		System.out.println("Second max: "+smax);
	}

}
