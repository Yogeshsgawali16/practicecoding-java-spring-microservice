package com.OOPSUDEMEY.OnlineShoping;

public class Address {
	String City;
	String State;
	int pincode;

	public Address(String city, String State, int pincode) {
		this.City = city;
		this.State = State;
		this.pincode = pincode;
	}

	void displayAddress() {
		System.out.println("State " + State + " City " + City + " Pincode " + pincode);
	}
}
