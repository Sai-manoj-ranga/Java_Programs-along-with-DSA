package com.vcubeprograms;

import java.math.BigDecimal;
import java.math.BigInteger;

public class DataTypes1 {
	//primitive data types
	byte b=127;
	short s=55;
	int in=999;
	long l=63576353232L;
	float f=65.86f;
	double d=64372.098678;
	char c=67;
	boolean boo=true;
	//Autoboxing: AB in Java is the automatic conversion of a 
	//primitive data type into its corresponding wrapper class object by the Java compiler.
	short ss=b;
	int inn=s;
	long ll=in;
	double dd=s;
	//Auto UnBoxing: AUB in java is the conversion of wrapper object data types into
	//primitive data types.
	byte bb=(byte)s;
	int sa=(int)l;
	float sai=(float)d;
	short saim=(short)d;
	//Non Primitive Data Types
	BigInteger big=new BigInteger("7736763782368736873268347637863783");
	BigInteger big1=new BigInteger("43786784263768763786378632");
	String so=new String("Sai Manoj");
	BigDecimal bde=new BigDecimal(6483643833436348634393279327937327292332.38736836826896328632632832);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DataTypes1 d=new DataTypes1();
		System.out.println("--------Primitive Data Types---------");
		System.out.println(d.b);
		System.out.println(d.s);
		System.out.println(d.in);
		System.out.println(d.l);
		System.out.println(d.f);
		System.out.println(d.d);
		System.out.println(d.c);
		System.out.println(d.boo);
		System.out.println("----------AutoBoxing----------------");
		System.out.println(d.ss);
		System.out.println(d.inn);
		System.out.println(d.dd);
		System.out.println(d.ll);
		System.out.println("-----------AutoUnboxing--------------");
		System.out.println(d.bb);
		System.out.println(d.sa);
		System.out.println(d.sai);
		System.out.println(d.saim);
		System.out.println("--------Non Primitive DataTypes------");
		System.out.println(d.big);
		System.out.println(d.big1);
		System.out.println("Addition: "+d.big.add(d.big1)); 
		System.out.println("Multiplication: "+d.big.multiply(d.big1));
		System.out.println("HashCode: "+d.big.hashCode());
		System.out.println("Power of big: "+d.big.pow(3));
		System.out.println(d.so);
		System.out.println(d.bde);
		System.out.println(d.bde.doubleValue());
	}

}
