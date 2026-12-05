package com.starPatterns;

import java.util.Scanner;

public class TestDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a value n: ");
		int n=sc.nextInt();
		butterfly(n);
		hallowSquare(n);
		xpattern(n);
		zpattern(n);
		vpattern(n);
		apattern(n);
		cpattern(n);
		opattern(n);
		oxpattern(n);
		hpattern(n);
	}

	private static void hpattern(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(j==1||j==n||i==n/2+1) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}

	private static void oxpattern(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==1||i==n||j==1||j==n||i==j||(i+j)==n+1) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		
	}

	private static void opattern(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==1||i==n||j==1||j==n) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		
	}

	private static void cpattern(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==1||i==n||j==1) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}

	private static void apattern(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i+j==n+1||i==n/2+1) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			for(int j=1;j<=n;j++) {
				if(i==j||i==n/2+1){
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println();
	}

	private static void vpattern(int n) {
		for(int i=1;i<=n/2;i++) {
			for(int j=1;j<=n;j++) {
				if(i==j||i+j==(n+1)){
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println();
	}

	private static void zpattern(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==1||i==n||i+j==(n+1)){
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println();
	}

	private static void xpattern(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==j||(i+j)==n+1) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println();
	}

	private static void hallowSquare(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=n;j>=i;j--) {
				System.out.print(" *");
			}
			for(int j=1;j<(2*i)-1;j++) {
				System.out.print("  ");
			}
			for(int j=n;j>=i;j--) {
				System.out.print(" *");
			}
			System.out.println();
		}
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(" *");
			}
			for(int j=1;j<=2*(n-i);j++) {
				System.out.print("  ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(" *");
			}
			System.out.println();
		}
		
	}

	private static void butterfly(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(" *");
			}
			for(int j=1;j<=2*(n-i);j++) {
				System.out.print("  ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(" *");
			}
			System.out.println();
		}
		for(int i=1;i<=n;i++) {
			for(int j=n;j>i;j--) {
				System.out.print(" *");
			}
			for(int j=1;j<=(2*i);j++) {
				System.out.print("  ");
			}
			for(int j=n;j>i;j--) {
				System.out.print(" *");
			}
			System.out.println();
		}
	}

}
