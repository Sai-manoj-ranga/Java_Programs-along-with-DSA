package com.vcubeprograms;

public class Kth_largest_Element {

	public static void main(String[] args) {
		int[] arr= {2,16,5,8,7,45,3,5};
		int k=6;
		kthLargestElement(arr,k);
	}

	private static void kthLargestElement(int[] arr, int k) {
		int largest=Integer.MAX_VALUE;
		k=k%arr.length;
		for(int i=1;i<=k;i++) {
			int max=Integer.MIN_VALUE;
			int index=-1;
			for(int j=0;j<arr.length;j++) {
				if(arr[j]>max&&arr[j]<largest) {
					max=arr[j];
					index=j;
				}
			}
			largest=max;
			System.out.println("Largest number of index "+index+" : "+largest);
		}
		System.out.println("K="+k+"th Largest Element: "+largest);
	}

}
