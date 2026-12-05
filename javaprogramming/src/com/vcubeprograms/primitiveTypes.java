package com.vcubeprograms;

public class primitiveTypes {
	void display(int value) {
		System.out.println("Integer value");
	}
	void display(String s) {
		System.out.println("String method");
	}
	static void display(double d) {
		System.out.println("Double method");
	}
	static void display(byte b) {
		System.out.println("Byte method");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		primitiveTypes p=new primitiveTypes();
		p.display('A');
		display(10.5f);
		p.display(127);

	}

}
