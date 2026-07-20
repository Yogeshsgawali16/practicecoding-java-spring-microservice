package com.OOP.Udemy;

class vehicle {
	void show() {
		System.out.println("Vehicles ");
	}
}

class demo extends vehicle {
	void cars() {
		System.out.println(" Car..");
	}
}

public class SingleIihertances {
	public static void main(String[] args) {
		demo demo = new demo();
		demo.cars();
		demo.show();
	}

}
