package com.oops;

public class Mobile {
	
	String model;
	String brand;
	double price;
	
	@Override
	public String toString() {
		return "Mobile:[ Model: "+model+" Brand: "+brand+" Price: "+price+" ]";
	}
	

	public static void main(String[] args) {
		Mobile m=new Mobile();
		int a=0x2b2fa4f7;
		System.out.println(m);
		System.out.println(m.getClass());
		System.out.println(m.hashCode());
		System.out.println(a);
		Mobile m1=new Mobile();
		Mobile m2=m1;
		System.out.println(m.equals(m1));
		System.out.println(m1.equals(m2));
	}

}
