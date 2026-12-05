package com.constructors;

public class Movie {
	String mname="Irumudhi";
	String mdirector;
	String hero;
	String actress;
	double budget;
	double gross;
	public Movie() {
		System.out.println("No args constructor");
	}
	public Movie(String mname,double budget){
		this.mname=mname;
		this.budget=budget;
	}
	public Movie(String mdirector, String hero) {
		this.mdirector = mdirector;
		this.hero = hero;
	}
	public Movie(String actress) {
		this.actress=actress;
	}
	//Copying one constructor data values into another constructor
	public Movie(Movie m,Movie m1,Movie m2) {
		this.mname=m.mname;
		this.budget=m.budget;
		this.mdirector=m1.mdirector;
		this.hero=m1.hero;
		this.actress=m2.actress;
	}
	//Copying the already constructed data in another constructor
	public Movie(Movie m3,double gross) {
		this.mname=m3.mname;
		this.budget=m3.budget;
		this.mdirector=m3.mdirector;
		this.hero=m3.hero;
		this.actress=m3.actress;
		this.gross=gross;
	}
	
	public static void main(String[] args) {
		Movie m=new Movie("Irumudi",50000000.00);
		m.display();
		Movie m1=new Movie("Sai Manoj","Ravi Teja");
		m1.display();
		Movie m2=new Movie("Anushka");
		m2.display();
		Movie m3=new Movie(m,m1,m2);
		m3.display();
		Movie m4=new Movie(m3,1000000000.00);
		m4.display();
		//Copying object data directly.
		Movie m5=m4;
		m5.display();

	}
	void display() {
		System.out.println("=====================================");
		System.out.println("Movie name:"+mname);
		System.out.println("Movie Director: "+mdirector);
		System.out.println("Movie hero: "+hero);
		System.out.println("Movie heroine: "+actress);
		System.out.println("Movie budget: "+budget);
		System.out.println("Movie Gross: "+gross);
	}

}
class Kalki extends Movie{
	String mname="Kalki";
	void display() {
		System.out.println("Movie name: "+super.mname);
	}
	public static void main(String[] args) {
		Kalki k1=new Kalki();
		k1.display();
	}
}
