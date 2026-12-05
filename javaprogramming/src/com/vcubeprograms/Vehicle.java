package com.vcubeprograms;

public class Vehicle {
	String type="8 wheeler";
	Vehicle(String type){
		this.type=type;
	}

}

class Car extends Vehicle{
	String brand;
	double price;
	Car(String type,String brand,double price){
		super(type);
		this.brand=brand;
		this.price=price;
	}
	public static void main(String[] args) {
		Car c=new Car("8-wheeler","TATA",2500000.00);
		c.display();
	}
	void display() {
		System.out.println("Type of the Vehicle: "+type);
		System.out.println("Brand of the Vehicle: "+brand);
		System.out.println("price of the Vehicle: "+price);
	}

}

class ElectricCar extends Car {
	double batteryCapacity;
	ElectricCar(String type,String brand,double price,double batteryCapacity){
		super(type,brand,price);
		this.batteryCapacity=batteryCapacity;
	}
	public static void main(String[] args) {
		ElectricCar e=new ElectricCar("4-Wheeler","Volkswagen",1900000,9000.95);
		e.display();
	}
	void display() {
		System.out.println("Type of the Vehicle: "+type);
		System.out.println("Brand of the Vehicle: "+brand);
		System.out.println("price of the Vehicle: "+price);
		System.out.println("BatteryCapacity of the Vehicle: "+batteryCapacity);	
	}

}


/*
	1. Create a Java program to fulfill the following requirements: › Create a
 * Vehicle class with a field type and a one-argument constructor accepting
 * type. › Create a Car class that extends Vehicle, brand and price, and a
 * three-argument constructor accepting type, brand, and price. > Create an
 * ElectricCar class that extends Car, with a field batteryCapacity and a
 * four-argument constructor accepting type, brand, price, and batteryCapacity.
 * > In the ElectricCar class, create an object by passing all four values. ›
 * The values should be passed from Electriccar to Car, and from Car to Vehicle
 * through constructor chaining. › Create a display() method inside Electriccar
 * and print type, brand, price, and batterycapacity.
 */
