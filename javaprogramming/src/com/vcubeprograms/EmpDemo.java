package com.vcubeprograms;

public class EmpDemo {
	String empname;
	double sal;
	String companyName;
//	EmpDemo(String empname,double sal,String companyName){
	//	this.empname=empname;
	//	this.sal=sal;
	//	this.companyName=companyName;
//	}
	void method(String empname,double sal,String companyName){
		this.empname=empname;
		this.sal=sal;
		this.companyName=companyName;
		
	}
	void display() {
		System.out.println("Employee name:"+empname);
		System.out.println("Employee Company: "+companyName);
		System.out.println("Employee Salary: "+sal);
	}

	public static void main(String[] args) {
	//	EmpDemo e=new EmpDemo("Sai Manoj",750000,"Infosys");
	//	e.display();
		EmpDemo e1=new EmpDemo();
		e1.method("Sai Manoj",9000000.00,"TCS");
		e1.display();
	}

}
