package com.polymorphism;
//Compile time polymorphism
public class Payment {
	
	public void payment(double amount){
		System.out.println("Amount in cash");
	}
	public void payment (int creditcard_no,double amount){
		System.out.println("Amount in Cards");
		
	}
	public void payment (String upi_id,double amount){
		System.out.println("Amount in UPI");
		
	}

	public static void main(String[] args) {
		
		double amount=20;
		
		
		Payment p=new Payment();
		p.payment(0);
		p.payment(1, 0);
		p.payment("aditi@sbi", 0);
	}
	

}
