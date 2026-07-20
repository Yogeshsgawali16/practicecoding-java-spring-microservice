package com.OOPSUDEMEY.Bank;

public class Account {

	int accountname;
	double balance;
	Customer customer;

	public Account(int accountname, double balance, Customer customer) {
		this.accountname = accountname;
		this.balance = balance;
		this.customer = customer;
	}

	void deposit(double amount) {
		balance += amount;

		System.out.println("Deposited: ₹" + amount);
	}

	void withdraw(double amount) {
		if (amount <= balance) {
			balance -= amount;
			System.out.println(" Withdraw : ₹ " + amount);
		}

		else {
			System.out.println("Insufficient balance!");
		}

	}

	void checkBalance() {
		System.out.println("Current Balance: ₹" + balance);
	}

}
