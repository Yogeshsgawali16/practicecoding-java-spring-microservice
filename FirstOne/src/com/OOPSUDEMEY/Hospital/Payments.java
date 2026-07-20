package com.OOPSUDEMEY.Hospital;

public class Payments {

	String paymentsMethod;
	Double amount;
	boolean status;

	public Payments(String paymentsMethod, Double amount) {
		this.paymentsMethod = paymentsMethod;
		this.amount = amount;
	}

	void makePayments() {

		if (amount > 0) {
			status = true;
			System.out.println("Payment of ₹" + amount + " successful.");
		} else {
			status = false;
			System.out.println("Payment failed!");
		}

	}

}
