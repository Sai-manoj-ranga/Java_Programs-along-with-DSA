package com.vcubeprograms;

import java.util.Arrays;

public class MoveZeros {

	public static void main(String[] args) {
		int[] a = { 1, 0, 9, 4, 0, 0, 5, 0 };
		int index = a.length - 1;
		for (int i = a.length - 1; i >= 0; i--) {
			if (a[i] != 0) {
				a[index] = a[i];
				index--;
			}
		}
		while (index >= 0) {
			a[index] = 0;
			index--;
		}
		System.out.println(Arrays.toString(a));
	}
}
