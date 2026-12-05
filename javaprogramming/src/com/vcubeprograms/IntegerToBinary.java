package com.vcubeprograms;

import java.util.Scanner;

public class IntegerToBinary {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n=sc.nextInt();
		int s=1001;
		convertIntegertoBinary(n);
		convertIntegertoOctal(n);
		convertBinarytoDecimal(s);
		convertOctaltoDecimal(s);
	}
	private static void convertOctaltoDecimal(int s) {
		int decimal=0;
		int pow=1;
		while(s>0) {
			int digit=s%10;
			decimal=decimal+digit*pow;
			pow=pow*8;
			s=s/10;
		}
		System.out.println("Decimal Number: "+decimal);
		
	}
	private static void convertBinarytoDecimal(int s) {
		int decimal=0;
		int pow=1;
		while(s>0) {
			int digit=s%10;
			decimal=decimal+digit*pow;
			pow=pow*2;
			s=s/10;
		}
		System.out.println("Decimal Number: "+decimal);
	}
	private static void convertIntegertoBinary(int n) {
		String s="";
		int r=0;
		while(n>0) {
			r=n%2;
			n=n/2;
			s=r+s;
		}
		System.out.println("Binary Number:"+s);
	}
	private static void convertIntegertoOctal(int n) {
		String s="";
		int r=0;
		while(n>0) {
			r=n%8;
			n=n/8;
			s=r+s;
		}
		System.out.println("Octal number: "+s);
	}
}
