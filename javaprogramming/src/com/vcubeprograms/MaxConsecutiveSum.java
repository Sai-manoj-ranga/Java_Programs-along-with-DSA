package com.vcubeprograms;

public class MaxConsecutiveSum {
	public static void main(String[] args) {
		int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
		int maxSum=Integer.MIN_VALUE;
		for(int i=0;i<arr.length-1;i++) {
			int sum=0;
			for(int j=i;j<arr.length;j++) {
				sum=sum+arr[j];
				if(maxSum<sum) {
					maxSum=sum;
				}
			}
		}
		System.out.println("Max Sum: "+maxSum);
	}
}
