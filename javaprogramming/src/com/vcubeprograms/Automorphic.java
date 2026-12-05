//2. Write a Java Program to check the given number is AutoMorphic Number
// Ex:- Input :- 5
//         Output:-25 it’s automorphic number 
// Explanation:- A number called automorphic if the number and last digits of it’s square result are same 
package com.vcubeprograms;

import java.util.Scanner;

public class Automorphic {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n=sc.nextInt();
		int square=n*n;
		int temp=n;
		int power=1;
		while(temp>0) {
			power=power*10;
			temp=temp/10;
		}
		if(square%power==n) {
			System.out.println("Automorphic");
		}
		else {
			System.out.println("Not a Automorphic");
		}
		
	}

}
