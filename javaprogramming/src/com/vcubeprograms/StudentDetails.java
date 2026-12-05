package com.vcubeprograms;

import java.math.BigInteger;

public class StudentDetails {
	BigInteger stId;
	String name;
	BigInteger age;
	String branch;
	String gender;
	String collegeName;
	void display() {
		System.out.println("Student Id: "+stId);
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Branch: "+branch);
		System.out.println("Gender: "+gender);
		System.out.println("College Name: "+collegeName);
	}
	public static void main(String[] args) {
		StudentDetails sd=new StudentDetails();
		sd.stId=new BigInteger("1000");
		sd.name="Sai Manoj";
		sd.age=new BigInteger("22");
		sd.gender="Male";
		sd.branch="CSE";
		sd.collegeName="RGM";
		sd.display();
		System.out.println("------------------------------");
		StudentDetails sd1=new StudentDetails();
		sd1.stId=new BigInteger("1001");
		sd1.name="Chinni";
		sd1.age=new BigInteger("24");
		sd1.gender="Female";
		sd1.branch="CSE";
		sd1.collegeName="VCube";
		sd1.display();
	}

}
