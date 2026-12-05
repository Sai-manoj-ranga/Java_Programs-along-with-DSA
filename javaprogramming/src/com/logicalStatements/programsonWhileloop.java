package com.logicalStatements;

public class programsonWhileloop {
	static int sum=0;
	static long rev=0;
	static int count=0;
	static void sumofNumber(long num) {
		while(num!=0) {
			long temp=num%10;
			sum+=temp;
			num/=10;
		}
		System.out.println("Sum of the digits: "+sum);
	}
	static void reverse(long num) {
		while(num>0) {
			long temp=num%10;
			rev=rev*10+temp;
			num/=10;
		}
		System.out.println("reverse of the digits: "+rev);
	}
	static void count(long num) {
		while(num!=0) {
			count++;
			num/=10;
		}
		System.out.println("Count : "+count);
	}
	public static void main(String[] args) {
		sumofNumber(38632);
		reverse(789654);
		count(123456);
	}

}
