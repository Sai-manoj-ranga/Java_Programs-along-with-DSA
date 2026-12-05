package com.vcubeprograms;

import java.util.Scanner;

public class CalculateBill {
	static int price=0;
	static double cost=0;
	static double dCharge=0;
	static double getPizzaPrice(char size) {
		switch(size) {
			case 'S'-> price=70;
			case 'M'-> price=100;
			case 'L'->price=150;
			default->{ 
				System.out.println("The size not available");
				price=0;
			}
		}
		return price;
	}
	static double calculatepizzaCost(double price,int quantity) {
		cost=price*quantity;
		return cost;
	}
	static double calculateDeliveryCharge(double distance,int quantity) {
		if(distance>=0&&distance<=10) {
			dCharge=70;
		}
		else if(quantity>100&&distance>=10&&distance<=20) {
			dCharge=8*quantity;
		}
		else if(distance>=11&&distance<=20&&quantity>100) {
			dCharge=15*quantity;
		}
		else {
			dCharge=150;
		}
		return dCharge;
		
	}
	static double calculateFinalBill(double pizzaCost,double deliveryCharge ) {
		return pizzaCost+deliveryCharge;
	}

	public static void main(String[] args) {
		System.out.println("Welcome to dominos house");
		@SuppressWarnings("resource")
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the size of the pizza: ");
		char size=Character.toUpperCase(sc.next().charAt(0));
		System.out.println("Enter the quantity: ");
		int quantity=sc.nextInt();
		System.out.println("Enter the distance between home to dominos house: ");
		double distance=sc.nextDouble();
		getPizzaPrice(size);
		double pizzaCost=calculatepizzaCost(price,quantity);
		double deliveryCharge=calculateDeliveryCharge(distance,quantity);
		double finalBill=calculateFinalBill(pizzaCost,deliveryCharge );
		System.out.println();
		System.out.println("----------------  Bill Receipt   ----------------------");
		System.out.println("Size : "+size);
		System.out.println("PIZZA cost : "+pizzaCost);
		System.out.println("Quantity : "+quantity);
		System.out.println("Distance : "+distance);
		System.out.println("Delivery Charges : "+deliveryCharge);
		System.out.println("Final bill invoice..=> "+finalBill);
		System.out.println("------------------------------------------------------");
		System.out.println();
		System.out.println("Enjoy your Day with our delicious Domino's Pizza");
		System.out.println("Thank you");

	}

}
