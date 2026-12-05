package com.vcubeprograms;

import java.util.Scanner;

public class ZoomRentals {
	double rentPerday;
	static double insu=500;
	static String msg="---Welcome to Zoom Cars---";
	static void display(String name){
		System.out.println(msg);
		System.out.println("Happy to see you "+name);
		System.out.println();
	}
	void chooseCar(String car) {
		if(car.equalsIgnoreCase("Thar")) {
			rentPerday=2000;
		}
		else if(car.equalsIgnoreCase("Skoda")) {
			rentPerday=1500;
		}
		else if(car.equalsIgnoreCase("Toyota")) {
			rentPerday=2000;
		}
		else if(car.equalsIgnoreCase("Suzuki")) {
			rentPerday=1000;
		}
		else if(car.equalsIgnoreCase("Ford")) {
			rentPerday=2500;
		}
		else if(car.equalsIgnoreCase("MG_Hector")) {
			rentPerday=3000;
		}
		else if(car.equalsIgnoreCase("Hyndai")) {
			rentPerday=800;
		}
		else {
			rentPerday=6000;
		}
		
	}
	double calculatebasePay(double base,double insurance ) {
		double pay= base+insurance;
		return pay;
	}
	double calculateAmount(double pay,String carname,int numDays) {
		System.out.println("Car Booked: "+carname);
		double pays=pay+(rentPerday*numDays);
		return pays;
	}
	
	void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Customer name: ");
		String name =sc.nextLine();
		display(name);
		System.out.println("Enter the base amount for registration: ");
		double base=sc.nextDouble();
		
		double basePay=calculatebasePay(base,insu);
		System.out.println("Initial amount for rent a car: "+basePay);
		
		System.out.println("Enter the car you choose: ");
		String cname=sc.next();
		chooseCar(cname);
		System.out.println("Enter the number of days: ");
		int numDays=sc.nextInt();
		System.out.println("Total Amount for the rent of car: "+calculateAmount(basePay,cname,numDays));
	}

}
