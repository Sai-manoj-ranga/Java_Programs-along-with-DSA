package com.oopsEPIA;

public class Employee {
	private int employeeId;
	private String name;
	private double salary;
	public Employee() {}
	public Employee(int employeeId2, String name2, double salary2) {
		this.employeeId=employeeId2;
		this.name=name2;
		this.salary=salary2;
	}
	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	

}
