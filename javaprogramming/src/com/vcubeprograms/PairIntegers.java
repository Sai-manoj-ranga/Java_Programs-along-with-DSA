package com.vcubeprograms;

import java.util.Arrays;

public class PairIntegers {

	public static void main(String[] args) {
		int[] a= {7,0,1,4,3,6,5};
		Arrays.sort(a);
		int target=7;
		int l=0;
		int r=a.length-1;
		while(l<r) {
			int sum=a[l]+a[r];
			if(sum==target) {
				System.out.println(a[l]+" "+a[r]);
				l++;
				r--;
			}
			else if(sum>target) {
				r--;
			}
			else {
				l++;
			}
		}
	}

}
