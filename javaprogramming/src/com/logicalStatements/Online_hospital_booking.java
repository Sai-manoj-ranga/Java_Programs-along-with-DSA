package com.logicalStatements;

import java.util.Scanner;

public class Online_hospital_booking {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("--------------------  Welcome to Refill Life hospitals  -------------------- ");
		System.out.println("Enter name of Patient: ");
		String name=sc.nextLine();
		System.out.println("ENTER THE AGE OF "+name );
		int age=sc.nextInt();
		if(age<0) {
			System.out.println("Invalid Age Entry");
		}
		else if(age>=18) {
			System.out.println("ENTER THE TYPE OF PATIENT:");
			System.out.println("1.REGULAR    2.EMERGENCY");
			int type=sc.nextInt();
			if(type==1) {
				System.out.println("Appointement availablity: ");
				System.out.println("1.Available    2.Not Available");
				int availability=sc.nextInt();
				if(availability==1) {
					System.out.println("Regular Appointment Confirmed");
				}
				else if(availability==2){
					System.out.println("You are requested to choose another regular slot.");
				}
				else {
					System.out.println("Invalid Appointment availability");
				}
			}
			else if(type==2) {
				System.out.println("Appointement availablity: ");
				System.out.println("1.Available    2.Not Available");
				int availability=sc.nextInt();
				if(availability==1) {
					System.out.println("Emergency Appointment Confirmed");
				}
				else if(availability==2) {
					System.out.println("Emergency Slot not available.");
				}
				else {
					System.out.println("Invalid Appointment availability");
				}
			}
			else {
				System.out.println("Invalid patient type");
			}
		}
		else {
			System.out.println("The patients directly can visit the hospital");
				
		}
			
	}
}


