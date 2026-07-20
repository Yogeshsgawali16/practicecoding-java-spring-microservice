package com.OOPSUDEMEY.Bank;

public class Transaction {
	String type;
	double amount;

	public Transaction(String type, double amount) {
		this.type = type;
		this.amount = amount;
	}

	void displayTransaction() {
		System.out.println("Transaction: " + type + " | Amount: ₹" + amount);
	}

}
