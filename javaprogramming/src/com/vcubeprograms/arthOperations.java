package com.vcubeprograms;

import java.util.Scanner;

public class arthOperations {
	 void addition(int a,int b) {  
		int c=a+b;
		System.out.println("Addition: "+c);
	}
	void sub(int a,int b) {
		int c=a-b;
		System.out.println("Subtraction: "+c);
	}
	void multiply(int a,int b) {
		int c=a*b;
		System.out.println("Multiplication: "+c);
	}
	void divide(int a,int b) {
		int c=a/b;
		System.out.println("Divison: "+c);
		
	}
	int add(int a,int b) {  
		int c=a+b;
		return c;
	}
	int subt(int a,int b) {
		int c=a-b;
		return c;
	}
	int product(int a,int b) {
		int c=a*b;
		return c;
	}
	int div(int a,int b) {
		int c=a/b;
		return c;
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a,b,d values:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		arthOperations as=new arthOperations();
		System.out.println("Addition: "+as.add(a, b));
		System.out.println("Subtraction: "+as.subt(a,b));
		System.out.println("Product: "+as.product(a,b));
		System.out.println("Division: "+as.div(a,b));
		as.addition(a,b);
		as.sub(a,b);
		as.multiply(a,b);
		as.divide(a,b);
		
	}

}
