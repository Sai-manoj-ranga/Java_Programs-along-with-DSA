//1. Write a Java program to display the multiplication table of given number 
//2.write a Java program to find the given number is prime number or not .

package com.logicalStatements;

import java.util.Scanner;

public class TestLp1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number for multiplication table: ");
		int n=sc.nextInt();
		System.out.println("Upto how may values:");
		int s=sc.nextInt();
		multiplication(n,s);
		primeNumbers(n);
		
	}

	private static void primeNumbers(int n) {
		for(int i=2;i<n;i++) {
			if(isPrime(i)) {
				System.out.println(i);
			}
		}
		
	}

	private static boolean isPrime(int n) {
		boolean status=true;
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				status=false;
				break;
			}
		}
		return status;
	}
	//
	private static void multiplication(int n,int s) {
		for(int j=n;j<=n+4;j++) {
			for(int i=1;i<=s;i++) {
				System.out.println(j+" X "+i+" = "+(j*i));
			}

		}
	}

}
