package com.oops;
//Shallow Copy: Copying one object data into another object data to provide 
//reusability of the data using clone() method.
class Students implements Cloneable{
	int id;
	String name;
	Address address;
	
	@Override
	public Object clone() throws CloneNotSupportedException{
		return super.clone();
	}

	public Students(int id, String name, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}
	
}
class Address{
	String city;
	public Address(String city) {
		super();
		this.city=city;
	}
	
}

public class TestShallowCopy {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Address add=new Address("Manglore");
		Students s=new Students(1,"Sai Manoj",add);
		System.out.println(s.id);
		System.out.println(s.name);
		System.out.println(s.address.city);
		Students s1=(Students) s.clone(); //Shallow Copy
		System.out.println(s1.id);
		System.out.println(s1.name);
		System.out.println(s1.address.city);
		s1.id=2;
		s1.name="Ranga Sai ";
		s1.address.city="Banglore";
		System.out.println(s1.id);
		System.out.println(s1.name);
		System.out.println(s1.address.city);
		System.out.println("---------------------");
		System.out.println(s.id);
		System.out.println(s.name);
		System.out.println(s.address.city);


	}

}
