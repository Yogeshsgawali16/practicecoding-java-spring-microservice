package com.OOPSUDEMEY.Bank;

public class Bank {

	void performtransaction(Account account, Transaction transaction) {

		if (transaction.type.equalsIgnoreCase("Deposit")) {
			account.deposit(transaction.amount);
		} else if (transaction.type.equalsIgnoreCase("WithDraw")) {
			account.withdraw(transaction.amount);

		} else {
			System.out.println("Invalid Tranctions type ");
		}
		account.checkBalance();
	}

}
