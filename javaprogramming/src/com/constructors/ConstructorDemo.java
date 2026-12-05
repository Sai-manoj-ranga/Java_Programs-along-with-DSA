package com.constructors;
//If a class does not have any other constructors then java compiler will create a default constructor
//If a class has either no args or parameterized or any other constructors java compiler will not create default constructor.
//If a class has parameterized constructor then if we want to create an object with 
//no parameters then we must create no args constructor.
public class ConstructorDemo {
	int sid;
	String sname;
	double fee;
	//No args Constructor
	ConstructorDemo(){
		System.out.println("No arguments constructor is called");
	}
	//If we use different names for arguments we can use or not depends on our ability but using this improves readability.
	//If we use similar names as Instance variables we must use this keyword to refer to the variable.
	ConstructorDemo(int s,String n,double f){
		System.out.println("Parameterized Constructor called");
		System.out.println(s);
		System.out.println(n);
		System.out.println(f);
		//this.sid=s;
		//this.sname=n;
		//this.fee=f;
	}

	public static void main(String[] args) {
		ConstructorDemo d=new ConstructorDemo();
		System.out.println(d.sid);
		System.out.println(d.sname);
		System.out.println(d.fee);
		ConstructorDemo d1=new ConstructorDemo(11,"Sai ",189999.99);
		//System.out.println(d1.sid);
		//System.out.println(d1.sname);
		//System.out.println(d1.fee);
		
	}

}
