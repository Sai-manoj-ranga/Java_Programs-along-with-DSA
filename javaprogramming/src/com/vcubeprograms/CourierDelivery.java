package com.vcubeprograms;

public class CourierDelivery {
	String custName;
	int courierId;
	String source;
	String destination;
	static int numCouriers;
	static int weight;
	int deliveryAmount;
	static int totalCouriers;
	static int totalWeight;
	static int totalAmountCollected;
	static int priceperkg=100;
	static int totalCouriersbooked=0;
	static int totalWeightofCouriers=0;
	static int totalAmountCollectedToday;
	static{ 
		System.out.println("Welcome to QuickShip courier ");
		System.out.println();
	}
	void bookCourier() {
		totalCouriers+=numCouriers;
		System.out.println("Total Couriers booked:"+totalCouriers);
		totalWeight=numCouriers*weight;
		System.out.println("Total Weight: "+totalWeight);
		deliveryAmount=weight*priceperkg;
		System.out.println("Delivery amount per courier:"+deliveryAmount);
		totalAmountCollected=numCouriers*deliveryAmount;
		System.out.println("Total Amount: "+totalAmountCollected);
		System.out.println("--- Booking Successful ---");
	}
	void displayCourierDetails() {
		System.out.println();
		System.out.println("-------Customer details--------");
		System.out.println("Customer Name: "+custName);
		System.out.println("courier id: "+courierId);
		System.out.println("source: "+source);
		System.out.println("Destination: "+destination);
		System.out.println();
	}
	static void displayTodayCollection() {
		System.out.println();
		System.out.println("----Today Booked Details----");
		totalCouriersbooked+=numCouriers;
		totalWeightofCouriers+=numCouriers*weight;
		totalAmountCollectedToday+=totalAmountCollected+(2/100);
		System.out.println("Total Couriers today : "+totalCouriersbooked);
		System.out.println("Total weight to deliveried: "+totalWeightofCouriers+" kg");
		System.out.println("Sales of today: Rs."+ totalAmountCollectedToday);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CourierDelivery cd=new CourierDelivery();
		cd.custName="Sai ";
		cd.courierId=1991;
		cd.source="Nandyal";
		cd.destination="KPHB";
		numCouriers=4;
		weight=12;
		cd.displayCourierDetails();
		cd.bookCourier();
		displayTodayCollection();
		
		CourierDelivery cd1=new CourierDelivery();
		cd1.custName="Manoj ";
		cd1.courierId=1992;
		cd1.source="Nandyal";
		cd1.destination="KPHB";
		numCouriers=5;
		weight=11;
		cd1.displayCourierDetails();
		cd1.bookCourier();
		displayTodayCollection();
		

	}

}
