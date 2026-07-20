package com.OOP.Udemy;

abstract class carsss {
	abstract void start();

}

public class Abstactions extends carsss {
	public static void main(String[] args) {
		Abstactions abstactions = new Abstactions();
		abstactions.start();
	}

	void start() {
		// TODO Auto-generated method stub
		System.out.println("BMW starts with button");
	}

}
