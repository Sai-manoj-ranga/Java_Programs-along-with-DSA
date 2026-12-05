package com.consolebasedapplication;

import java.util.Scanner;

public class ElectricityBill {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the user name:");
		String user=sc.nextLine();
		System.out.println("Enter the type of connection");
		String type=sc.next().toUpperCase();
		double charge=0;
		System.out.println("Enter the number of units consumed: ");
		double units=sc.nextDouble();
		switch(type) {
			case "DOMESTIC"->{
				if(units>0&&units<300) {
					charge=units*2;
				}
				else if(units>=300) {
					charge=units*3;
				}
				else {
					System.out.println("Invalid");
					charge=0;
				}
			}
			case "COMMERCIAL"->{
				if(units>0&&units<=100) {
					charge=units*4;
				}
				else if(units>100&&units<300) {
					charge=units*6;
				}
				else if(units>300) {
					charge=units*8;
				}
				else {
					System.out.println("Invalid entry");
					charge=0;
				}
				
			}
			default->System.out.println("Invalid Connection type");
		}
		System.out.println("--------  Bill  -------");
		System.out.println();
		System.out.println("Consumer : "+user);
		System.out.println("Connection Type: "+type);
		System.out.println("Units Consumed : "+units);
		System.out.println("Bill for "+units+" Consumed: "+charge);
		System.out.println("GST+SGST Tax 4%: "+charge*0.04);
		System.out.println("Total_bill : "+(charge+(charge*0.04)));
		System.out.println("----------------------------------------");

	}

}
