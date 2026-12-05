package com.vcubeprograms;

public class SpiralMatrix {

	public static void main(String[] args) {
		int n=4;
		int a[][]= new int[n][n];
		int top=0;
		int bottom=n-1;
		int left=0;
		int right=n-1;
		int num=1;
		while(top<=bottom && left<=right) {
			//top line 1 2 3 4
			for(int i=left;i<=right;i++) {
				a[top][i]=num++;
			}
			top++;
			//top to bottom
			for(int i=top;i<=bottom;i++) {
				a[i][right]=num++;
			}
			right--;
			//right to left
			for(int i=right;i>=left;i--) {
				a[bottom][i]=num++;
			}
			bottom--;
			for(int i=bottom;i>=top;i--) {
				a[i][left]=num++;
			}	
			left++;
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.printf("%3d",a[i][j]);
			}
			System.out.println();
		}
	}

}
