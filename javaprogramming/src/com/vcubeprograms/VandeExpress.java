package com.vcubeprograms;
import java.util.*;
public class VandeExpress {
	String passengerName;
	int age;
	String source;
	String destination;
	int numTickets;
	String signature;
	static int price=500;
	static int totalAmount;
	int ticketAmount;
	static {
		System.out.println("Welcome to Vande Express thank you for chossing !!");
		System.out.println("--------------------------------------------------------");
	}
	void bookticket() {
		int ticketAmount=price*numTickets;
		System.out.println();
		System.out.println("Name: "+passengerName);
		System.out.println("Age: "+age);
		System.out.println("source: "+source+" ---> "+" Destination: "+destination);
		System.out.println("Ticket Amount: "+ticketAmount);
		System.out.println("                         sign : "+signature);
		System.out.println();
	}
	void totalAmount() {
		totalAmount+=ticketAmount;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		VandeExpress v=new VandeExpress();
		System.out.print("Enter name:");
		v.passengerName=sc.nextLine();
		System.out.print("Enter age:");
		v.age=sc.nextInt();
		System.out.print("Enter from source:");
		v.source=sc.next();
		System.out.print("Enter to destination:");
		v.destination=sc.next();
		System.out.print("Enter number of tickets:");
		v.numTickets=sc.nextInt();
		System.out.print("Sign the ticket:");
		v.signature=sc.next();
		v.bookticket();
		v.totalAmount();
		
		VandeExpress v1=new VandeExpress();
		System.out.print("Enter name:");
		v1.passengerName=sc.nextLine();
		sc.next();
		System.out.print("Enter age:");
		v1.age=sc.nextInt();
		System.out.print("Enter from source:");
		v1.source=sc.next();
		System.out.print("Enter to destination:");
		v1.destination=sc.next();
		System.out.print("Enter number of tickets:");
		v1.numTickets=sc.nextInt();
		System.out.print("Sign the ticket:");
		v1.signature=sc.next();
		v1.bookticket();
		v1.totalAmount();
		System.out.println("Total Amount"+totalAmount);

		
	}

}
