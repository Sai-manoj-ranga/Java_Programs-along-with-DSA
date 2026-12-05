package com.vcubeprograms;

public class Zigzag_matrix {

	public static void main(String[] args) {
		int n=4;
		int [][]arr=new int[n][n];
		int num=1;
		for(int i=0;i<n;i++) {
			if(i%2==0) {
				for(int j=0;j<n;j++) {
					arr[i][j]=num++;
				}
			}
			else {
				for(int j=n-1;j>=0;j--) {
					arr[i][j]=num++;
				}
			}
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.printf("%3d",arr[i][j]);
			}
			System.out.println();
		}
		System.out.println();
		reverseZigzag(n);
	}
	static void reverseZigzag(int n){
		int arr[][]=new int[n][n];
		int num=1;
		for(int i=0;i<n;i++) {
			if(i%2!=0) {
				for(int j=0;j<n;j++) {
					arr[i][j]=num++;
				}
			}
			else {
				for(int j=n-1;j>=0;j--) {
					arr[i][j]=num++;
				}
			}
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.printf("%3d",arr[i][j]);
			}
			System.out.println();
		}
	}

}
