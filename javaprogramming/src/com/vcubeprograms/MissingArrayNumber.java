package com.vcubeprograms;

public class MissingArrayNumber {

	public static void main(String[] args) {
		int arr[]= {1,2,4,5,9};
		int j=1;
		for(int i=0;i<arr.length-1;i++) {
			int k=arr[j]-arr[i];
			if(k>1) {
				while(k>1) {
					System.out.print(arr[j]-k+1 +" ");
					k--;
				}
			}
			j++;
		}
	}

}
