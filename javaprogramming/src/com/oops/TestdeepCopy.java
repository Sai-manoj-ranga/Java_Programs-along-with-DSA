package com.oops;


class Employees{
	int eid;
	String ename;
	double salary;
	Addresses address;
	public Employees(int eid, String ename, double salary, Addresses address) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.salary = salary;
		this.address = address;
	}
	public Employees(Employees emp) {
		this.eid=emp.eid;
		this.ename=emp.ename;
		this.salary=emp.salary;
		this.address=new Addresses(emp.address);
	}
	
	
}
class Addresses{
	String city;

	public Addresses(String city) {
		super();
		this.city = city;
	}
	public Addresses(Addresses address) {
		this.city=address.city;
	}
}

public class TestdeepCopy {

	public static void main(String[] args) {
		Addresses add=new Addresses("Nandyal");
		Employees emp=new Employees(11,"Manoj",2500000.00,add);
		System.out.println(emp.eid);
		System.out.println(emp.ename);
		System.out.println(emp.salary);
		System.out.println(emp.address.city);
		
		Employees emp1=new Employees(emp);
		emp1.address.city="Banglore";
		emp1.eid=2;
		emp1.ename="Sai Manoj";
		emp1.salary=3000000.00;
		System.out.println(emp.eid);
		System.out.println(emp.ename);
		System.out.println(emp.salary);
		System.out.println(emp.address.city);
		System.out.println("============================");
		System.out.println(emp1.eid);
		System.out.println(emp1.ename);
		System.out.println(emp1.salary);
		System.out.println(emp1.address.city);
		

	}

}
