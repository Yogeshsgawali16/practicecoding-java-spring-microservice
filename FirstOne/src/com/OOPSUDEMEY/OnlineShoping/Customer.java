package com.OOPSUDEMEY.OnlineShoping;

public class Customer {
	int customerId;
	String name;
	Address address;

	public Customer(int customerId, String name, Address address) {
		this.customerId = customerId;
		this.name = name;
		this.address = address;
	}

	void displayCustomer() {
		System.out.println("Customer " + name);
		address.displayAddress();
	}

}
