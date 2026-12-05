package com.oops;

public class Teststudent {

	public static void main(String[] args) {
		Student s1=new Student(111,"Killer",26);
		System.out.println(s1);
//		Student s=new Student();
//		s.setSno(1);
//		s.setSname("Sai Manoj");
//		s.setSage(19);
		System.out.println(s1.getSno());
		System.out.println(s1.getSname());
		System.out.println(s1.getSage());

	}

}
