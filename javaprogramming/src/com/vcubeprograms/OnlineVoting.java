package com.vcubeprograms;

import java.util.Scanner;


public class OnlineVoting {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Happy to see you in Voting");
		System.out.println("Enter your Name: ");
		String name=sc.nextLine();
		System.out.println("Enter your age");
		int age=sc.nextInt();
		if(age<18) {
			System.out.println("You are  not Eligible for Voting");
		}
		else {
			System.out.println("you are Eligible to vote:");
			System.out.println("Enter the Gender: ");
			char gender=Character.toUpperCase(sc.next().charAt(0));
			if(gender=='M'||gender=='F') {
				System.out.println("Enter your Voter Id");
				long voterId=sc.nextLong();
				System.out.println("Place your vote");
				System.out.println("1:Gautam Paul  2:KA Paul  3:Mohan Paul  4:Manikanta Paul");
				int vote=sc.nextInt();
				switch(vote) {
				case 1->{
					System.out.println("Voted for Gautam Paul ");
				}
				case 2->{
					System.out.println("Voted for KA Paul");
				}
				case 3->{
					System.out.println("Voted for Mohan Paul");
				}
				case 4->
					System.out.println("Voted for Manikanta Paul");
				default->System.out.println("Voted for NOTA");
				}
				System.out.println("Thanks for Voting !!!");
			}
			else {
				System.out.println("You are not Eligible");
			}
		}
		
		
		
	}
}
