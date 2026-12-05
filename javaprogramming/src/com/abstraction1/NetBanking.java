package com.abstraction1;

public class NetBanking implements Payment {

	public static void main(String[] args) {
		NetBanking n=new NetBanking();
	}

	@Override
	public void makePayment() {
		System.out.println("Payments with Net Banking");
	}

}
