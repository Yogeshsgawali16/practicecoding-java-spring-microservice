package com.OOPSUDEMEY.Bank;

public class Main {

	public static void main(String[] args) {
		Customer customer = new Customer(101, "Yogesh");
		Account account = new Account(11, 98.890, customer);

		Bank bank = new Bank();
		Transaction transaction = new Transaction("deposit", 2000);
		bank.performtransaction(account, transaction);
		Transaction t2 = new Transaction("withdraw", 200);
		bank.performtransaction(account, t2);
		Transaction t3 = new Transaction("transfer", 100);
		bank.performtransaction(account, t3);

	}
}
