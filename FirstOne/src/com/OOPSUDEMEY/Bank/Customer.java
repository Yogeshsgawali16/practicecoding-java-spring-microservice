package com.OOPSUDEMEY.Bank;

public class Customer {
	int id;
	String name;

	public Customer(int id, String name) {
		this.id = id;
		this.name = name;
	}

	void display() {

		System.out.println("Customer Id : " + id);
		System.out.println("Customer Name : " + name);
	}
}
