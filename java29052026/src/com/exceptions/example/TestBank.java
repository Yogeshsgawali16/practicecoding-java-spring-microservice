package com.exceptions.example;

// Custom Exception
class InsufficientBalanceException extends Exception {
	public InsufficientBalanceException(String message) {
		super(message);
	}
}

// Main class
public class TestBank {

	double balance = 9000;

	// Method to withdraw
	void withdraw(double amount) throws InsufficientBalanceException {

		// Business logic using if condition
		if (amount > balance) {
			throw new InsufficientBalanceException("Insufficient Balance!");
		}

		balance -= amount;
		System.out.println("Withdrawal successful. Remaining: " + balance);
	}

	public static void main(String[] args) {
		TestBank bank = new TestBank();

		try {
			bank.withdraw(7000);
		} catch (InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		}
	}
}