package com.dsaproblems;

public class histogram {

	public static void main(String[] args) {
		int a[]= {2,1,5,6,2,3};
		int max=Integer.MIN_VALUE;
		for(int i=1;i<a.length;i++) {
			int count=0;
			for(int j=0;j<i;j++) {
				if(a[i]<=a[j]) {
					count++;
				}
				else {
					break;
				}
			}
			for(int j=i;j<a.length;j++) {
				if(a[i]<=a[j]) {
					count++;
				}
				else {
					break;
				}
			}
			max=Math.max(max,count*a[i]);
		}
		System.out.println("Largest Continuous Area: "+max);
	}

}
