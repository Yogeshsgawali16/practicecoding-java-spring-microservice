package com.OOPSUDEMEY.OnlineShoping;

public class Payment {
	String paymentMethod;
	double amount;
	boolean status;

	public Payment(String paymentMethod, double amount) {
		this.paymentMethod = paymentMethod;
		this.amount = amount;
	}

	void makePayment() {

		if (amount > 0) {
			status = true;
			System.out.println("Payment of ₹" + amount + " done using " + paymentMethod);
		} else {
			status = false;
			System.out.println("Payment failed! Invalid amount.");
		}

	}
}