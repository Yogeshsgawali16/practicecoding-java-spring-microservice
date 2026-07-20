package com.OOP.Udemy;

class Car {
	void vehicle() {
		System.out.println("This is a car");
	}
}

class Bmw extends Car {

	void bmw1() {

		System.out.println("BMW Car");
	}
}

class Audi extends Bmw {
	void audi() {
		System.out.println(" Audi Car");
	}
}

public class Inheritances {
	public static void main(String[] args) {
		Audi audi = new Audi();
		audi.vehicle();
		audi.audi();
		audi.bmw1();

	}
}
