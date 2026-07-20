package com.OOPSUDEMEY.Hospital;

public class Address {

	String City;
	String State;
	int PinCode;

	public Address(String City, String State, int pincode) {

		this.City = City;
		this.State = State;
		this.PinCode = pincode;
	}

	void addresspatients() {

		System.out.println("City : " + City + " State : " + State + "Pincode : " + PinCode);

	}

}
