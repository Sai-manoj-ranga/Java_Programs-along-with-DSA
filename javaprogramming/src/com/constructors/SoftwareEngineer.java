package com.constructors;

public class SoftwareEngineer {
	int id;
	String role;

	SoftwareEngineer() {
		System.out.println("No arg constructor called");
	}

	SoftwareEngineer(int id, String role) {
		this.id = id;
		this.role = role;
	}
	void display() {
		System.out.println("ID: "+id);
		System.out.println("ROLE: "+role);
	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		SoftwareEngineer s = new SoftwareEngineer();
		s.id = 199;
		s.role = "Analyst";
		s.display();
	}

}

class Employee extends SoftwareEngineer {
	String name;

	Employee(int id, String role, String name) {
		super(id,role);
		this.name = name;
	}

	void display() {
		System.out.println("Employee id: " + id);
		System.out.println("Employee designation: " + role);
		System.out.println("Employee name: " + name);
	}

	public static void main(String[] args) {
		Employee e = new Employee(101, "Software Engineer", "Sai Manoj");
		e.display();

	}
}
