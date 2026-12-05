package com.vcubeprograms;

import java.util.Scanner;

public class TestDemo2 {
	static boolean isPerfect(int n) {
		int sum=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0)
				sum+=i;
		}
		return sum==n;
		
	}
	static int maxfact(int n) {
		int max=1;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				max=Math.max(max,i);
			}
		}
		return max;
	}
	static int fact(int n) {
		if(n==0||n==1) {
			return 1;
		}
		return n*fact(n-1);
	}
	static void num(int n) {
		if(n<=100) {
			System.out.println( n+"  ");
			num(n+1);
		}
	}
	static void printNumChar(int n) {
		char ch='A';
		if(n<0||n>26) {
			System.out.println("Invalid input");
		}
		if(n==1) {
			System.out.println("A");
		}
		for(int i=2;i<=26;i++) {
			ch++;
			if(i==n) {
				System.out.println(i+"-->"+ ch);
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n=sc.nextInt();
		/*
		System.out.println("Maximum fact: "+maxfact(n)); 
		int count=0;
		for(int i=1;i<10000;i++) {
			if(isPerfect(i)) {
				count++;
				if(count==2) {
					System.out.println("Second perfect number:"+i);
				}
			}	
		}*/
		num(99);
		printNumChar(n);
	}
}
