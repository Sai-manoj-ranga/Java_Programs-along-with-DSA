//1. Write a Java Program to find the Single digit , double digit , triple digit 
//upto length prime numbers of a given number 
//Ex:- 12131456 Output :- 2,3,5,31,13,…. Upto length
package com.dsaproblems;

import java.util.HashSet;
import java.util.Scanner;

public class PrimeNumberFinding {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		long n=sc.nextInt();
		int count=0;
		long num1=n;
		while(n>0) {
			count++;
			n=n/10;
		}
		int div=10;
		HashSet<Long>set=new HashSet<>();
		for(int i=0;i<count;i++) {
			long num=num1;
			while(num>0) {
				long temp=num%div;
				if(isPrime(temp)) {
					if(set.add(temp)) {
						System.out.println(temp);
					}
				}
				num=num/10;
			}
			div=div*10;
		}
	}
	private static boolean isPrime(long n) {
		boolean status=true;
		if(n==0||n==1) {
			status=false;
		}
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				status=false;
				break;
				
			}
		}
		return status;
	}

}
