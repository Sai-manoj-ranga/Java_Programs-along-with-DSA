package com.vcubeprograms;

import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Random random=new Random();
		int r=random.nextInt(10)+1;
		for(int i=0;i<3;i++) {
			System.out.println("Guess a number from 1 to 10:");
			int n=sc.nextInt();
			if(n==r) {
				System.out.println("You Won ||||");
				break;
			}
			else {
				if(i>=2) {
					System.out.println("Better Luck next Time!!");
				}
				else {
					System.out.println("Try Again");
				}
			}
		}
		System.out.println("The random number generated: "+r);
	}
}
