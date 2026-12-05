package com.starPatterns;

import java.util.Scanner;

public class Right_side_Triangle {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the n value");
		int n=sc.nextInt();
		right_triangle(n);
		inversePyramid(n);
		right(n);
		pyramid(n);
		flowervase(n);
		
	}
	//Flower vase shape with combination of downward and upward pyramid
	private static void flowervase(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<i;j++) {
				System.out.print(" ");
			}
			for(int k=n;k>=i;k--) {
				System.out.print(" *");
			}
			System.out.println();
		}
		for(int i=1;i<=n;i++) {
			for(int j=n;j>i;j--) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(" *");
			}
			System.out.println();
		}
	}
	//Pyramid 
	private static void pyramid(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=n;j>i;j--) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(" *");
			}
			System.out.println();
		}
		System.out.println();
	}
	//Right Reverse Triangle
	public static void right_triangle(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<i;j++) {
				System.out.print("  ");
			}
			for(int k=n;k>=i;k--) {
				System.out.print(" *");
			}
			System.out.println();
		}
		System.out.println();
	}
	//Inverse Pyramid
	private static void inversePyramid(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<i;j++) {
				System.out.print(" ");
			}
			for(int k=n;k>=i;k--) {
				System.out.print(" *");
			}
			System.out.println();
		}
		System.out.println();
	}
	//Right Triangle
	public static void right(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=n;j>i;j--) {
				System.out.print("  ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(" *");
			}
			System.out.println();
		}
		System.out.println();
	}
	

}
