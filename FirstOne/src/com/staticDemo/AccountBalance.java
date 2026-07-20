package com.staticDemo;

public class AccountBalance {
	int balance = 1000;

	void withdraw(int amount) {
		balance = balance - amount;
		System.out.println(" Withdraw Amounts " + amount);
	}

	void checkbalance() {
		System.out.println("Check Balance :- " + balance);

	}

	static void calculateInterest(double principle, double rate, double time) {
		double interest = (principle * rate * time) / 100;

		System.out.println("Principal: " + principle);
		System.out.println("Rate: " + rate);
		System.out.println("Time: " + time);
		System.out.println("Interest: " + interest);

	}

	public static void main(String[] args) {

		AccountBalance accountBalance = new AccountBalance();

		accountBalance.checkbalance();
		accountBalance.withdraw(200);

		AccountBalance.calculateInterest(1000, 5, 2);
		accountBalance.checkbalance();
	}

}
