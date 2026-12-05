package com.constructors;

public class MovieCons {
	int mTicketPrice;
	String mName;
	int numTickets;
	String actor;
	//No args
	MovieCons(){
		this(100);
		System.out.println("Welcome to the Treater");
	}
	MovieCons(int mTicketPrice){
		this(100,3);
		System.out.println("Tickets Booked Suceessful");
		this.mTicketPrice=mTicketPrice;
	}
	MovieCons(int mTicketPrice,int numTickets){
		this(100,4,"Sahoo");
		System.out.println("The Tickets booked more than one sucess");
		this.mTicketPrice=mTicketPrice;
		this.numTickets=numTickets;
	}
	MovieCons(int mTicketPrice,int numTickets,String mName){
		this(100,3,"Kalki","Prabhas");
		System.out.println("The Tickets are booked for "+mName+" successfully");
		this.mTicketPrice=mTicketPrice;
		this.numTickets=numTickets;
		this.mName=mName;
	}
	MovieCons(int mTicketPrice,int numTickets,String mName,String actor){
		System.out.println("The Tickets booked for "+actor+" show...");
		this.mTicketPrice=mTicketPrice;
		this.numTickets=numTickets;
		this.mName=mName;
		this.actor=actor;
	}
	void display() {
		System.out.println("Movie Name: "+mName);
		System.out.println("Movie Ticket Price: "+mTicketPrice);
		System.out.println("Number of tickets booked: "+numTickets);
		System.out.println("Actor in the movie: "+actor);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MovieCons mo=new MovieCons();
		mo.display();
		System.out.println("=============================================");
		MovieCons m1=new MovieCons(150,4,"Darling");
		m1.display();
		System.out.println("=============================================");
		MovieCons m2=new MovieCons(150,4);
		m2.display();
		

	}

}
