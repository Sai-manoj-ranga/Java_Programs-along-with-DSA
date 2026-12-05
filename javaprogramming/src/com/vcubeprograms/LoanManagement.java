package com.vcubeprograms;

public class LoanManagement {
	String custName;
	double loanAmount;
	double intRate;
	double loanTenure;
	double calculateIntrest(double loanAmount,double intRate) {
		double simpleIntrest=(loanAmount*intRate*loanTenure)/100;
		return simpleIntrest;
	}
	double calculateTotalAmount(double simpleIntrest) {
		double totalPayable=loanAmount+simpleIntrest;
		return totalPayable;
		
	}
	double calculateMontlyEMI(double totalPayable,double loanTenure){
		double emi=totalPayable/(loanTenure*12);
		return emi;
		
	}
	void displaySummary(double simpleIntrest,double totalPayable,double emi) {
		System.out.println("Customer Name: "+custName);
		System.out.println();
		System.out.println("Total Loan amount: "+loanAmount);
		System.out.println("Loan Intrest Rate: "+intRate );
		System.out.println("Loan Tenure: "+loanTenure);
		System.out.println("Simple Intrest for loan Amount: "+simpleIntrest);
		System.out.println("Monthly EMI: "+emi);
		System.out.println("Total Amount along with loan amount: "+totalPayable);
		System.out.println();
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LoanManagement lm=new LoanManagement();
		lm.custName="Gautam";
		lm.loanAmount=500000;
		lm.intRate=12;
		lm.loanTenure=5;
		double intrest=lm.calculateIntrest(lm.loanAmount, lm.intRate);
		double payable=lm.calculateTotalAmount(intrest);
		double monthlyemi=lm.calculateMontlyEMI(payable, lm.loanTenure);
		lm.displaySummary(intrest,payable,monthlyemi);
		System.out.println("===========Receipt============");
		
		LoanManagement lm1=new LoanManagement();
		lm1.custName="Chandra ";
		lm1.loanAmount=1000000;
		lm1.intRate=5;
		lm1.loanTenure=6;
		double intrest1=lm1.calculateIntrest(lm1.loanAmount, lm1.intRate);
		double payable1=lm1.calculateTotalAmount(intrest);
		double monthlyemi1=lm1.calculateMontlyEMI(payable, lm1.loanTenure);
		lm1.displaySummary(intrest1,payable1,monthlyemi1);

	}

}
