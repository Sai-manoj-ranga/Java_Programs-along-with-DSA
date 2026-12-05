package com.logicalStatements;

import java.util.HashSet;
import java.util.Scanner;
public class HappyNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: " );
		int n=sc.nextInt();
		if(isHappy(n)) {
			System.out.println("Happy number");
		}
		else {
			System.out.println("Not a Happy Number");
		}
	}

	private static boolean isHappy(int n) {
		HashSet<Integer>hs=new HashSet<>();
		while(n!=1) {
			if(hs.contains(n)) {
				return false;
			}
			hs.add(n);
			int sum=0;
			while(n>0) {
				int digit=n%10;
				sum=sum+digit*digit;
				n=n/10;
			}
			n=sum;
		}
		return true;
	}
}
