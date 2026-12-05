package com.dsaproblems;

public class equilibriumIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {1,3,5,2,2};
		int l=0;
		int r=a.length-1;
		int lsum=0;
		int rsum=0;
		while(l<r) {
			lsum+=a[l];
			rsum+=a[r];
			if(lsum==rsum) {
				System.out.println("Index: "+(l+1));
				System.out.println("element: "+a[l+1]);
				break;
			}
			else if(lsum<rsum) {
				l++;
			}
			else {
				r--;
			}
		}
	}
}
