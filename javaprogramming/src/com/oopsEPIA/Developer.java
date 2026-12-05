package com.oopsEPIA;

public class Developer extends Employee{
	private String prgmLanguage;
	private String projectName;
	Developer(){
	}
	Developer(int employeeId,String name,double salary){
		super(employeeId,name,salary);
		
	}
	public static void main(String[] args) {
		Developer d=new Developer();
		d.prgmLanguage="java";
		d.projectName="Insurance Application";
		d.setEmployeeId(1);
		d.setName("Sai Manoj");
		d.setSalary(500000.00);
		System.out.println(d.getEmployeeId()+" "+"Name:"+d.getName()+"    Salary: "+d.getSalary());
		System.out.println("Project Assigned: "+d.projectName);
		System.out.println("Language worked on: "+d.prgmLanguage);
		Developer d1=new Developer(2,"Deepak",150000.00);
		System.out.println(d1.getEmployeeId()+" "+"Name:"+d1.getName()+"    Salary: "+d1.getSalary());	
	}

}
