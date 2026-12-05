package com.logicalStatements;

import java.util.Scanner;

public class forLoop {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		for (int i = 0; i < n; i++) {
			System.out.print(i + " "); // Printing whole numbers
			if (i % 2 == 0) {
				System.out.print("Even: " + i + " "); // even numbers
			} else
				System.out.println("Odd: " + i + " "); // odd numbers
		}
		System.out.println();
		// for(byte i=0;i<n;i++) {
		// System.out.print(i+" ");
		// }
		System.out.println();
		for (short i = 0; i < n; i++) {
			System.out.print(i + " ");
		}
		System.out.println();
		for (long i = 0; i < n; i++) {
			System.out.print(i + " ");
		}
		System.out.println();
	}

}
