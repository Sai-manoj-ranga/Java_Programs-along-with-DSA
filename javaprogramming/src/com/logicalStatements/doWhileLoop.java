package com.logicalStatements;

import java.util.Scanner;

public class doWhileLoop {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String yn;
		do {
			System.out.println("Enter the Cricketer Jersey No: ");
			int jerseyNo=sc.nextInt();
			switch(jerseyNo) {
				case 7 -> System.out.println("Dhoni");
				case 18 -> System.out.println("Virat Kohli");
				case 1 -> System.out.println("KL Rahul");
				case 2 -> System.out.println("Arshdeep singh");
				case 3 -> System.out.println("yuzvendra chahal");
				case 4 -> System.out.println("Natarajan");
				case 5 -> System.out.println("Sundhar");
				case 6 -> System.out.println("Shaha");
				case 8 -> System.out.println("Ravindra jadeja");
				case 9 -> System.out.println("Sanju samson");
				case 10 -> System.out.println("Sachin Tendullkar");
				case 11 -> System.out.println("Shami Mohammad");
				default -> System.out.println("No Cricketer with the jersey no "+jerseyNo);
			}
			System.out.println("Do you want to Continue: y/n");
			yn=sc.next();
		}
		while(yn.equalsIgnoreCase("Y"));
	}

}
