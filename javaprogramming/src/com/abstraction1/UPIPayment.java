package com.abstraction1;

class UPIPayment implements Payment {

	public static void main(String[] args) {
		Payment u=new UPIPayment();
		u.makePayment();
		Payment.displayMessage();
	}

	@Override
	public void makePayment() {
		System.out.println("Make Upi Payments");
		
	}

}
