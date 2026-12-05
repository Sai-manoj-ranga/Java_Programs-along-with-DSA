package com.oops;

public class ExceptionHandling {

	public static void main(String[] args) {
		try {
			String name=null;
			System.out.println(name.length());
		}
		catch(Exception e){
			e.printStackTrace();
		}
		try {
			int a[]=new int[4];
			a[0]=1;
			a[1]=2;
			a[2]=3;
			a[3]=4;
			a[4]=6;
			System.out.println(a[5]);
		}
		catch(Exception e) {
			System.out.println("In catch");
			e.printStackTrace();
		}
		Object ob="hello";
		try {
			Integer num=(Integer)ob;
			System.out.println(num);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}
}
