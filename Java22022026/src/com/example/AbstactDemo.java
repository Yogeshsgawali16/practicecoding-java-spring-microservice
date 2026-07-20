package com.example;

abstract class demo {

	int a;

	abstract void abstact();

	void abc() {

		System.out.println("ABc ");

	}

	public demo() {
		// TODO Auto-generated constructor stub
		System.out.println(" Called const");
	}

}

public class AbstactDemo extends demo {

	public static void main(String[] args) {

		AbstactDemo abstactDemo = new AbstactDemo();
		abstactDemo.abstact();
		abstactDemo.abc();

	}

	@Override
	void abstact() {
		// TODO Auto-generated method stub

	}

}
