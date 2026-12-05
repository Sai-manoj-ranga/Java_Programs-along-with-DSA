package com.oopsEPIA;

public class Tester extends Employee{
	private String testingTool;
	private String testingType;
	Tester(int empid,String name,double sal){
		super(empid,name,sal);
	}
	Tester(){}

	public static void main(String[] args) {
		Tester t=new Tester(3,"Vihaan",900000.00);
		t.testingTool="postman";
		t.testingType="validation";
		System.out.println(t.getEmployeeId()+" - Name: "+t.getName()+"  salary: "+t.getSalary());
		System.out.println(t.testingTool+" "+t.testingType);
	}

}
