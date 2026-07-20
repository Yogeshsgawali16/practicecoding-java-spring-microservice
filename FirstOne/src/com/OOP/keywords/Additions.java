package com.OOP.keywords;

public class Additions {

	int a = 10;
	int b = 20;
	String name = "Yogesh";

	int sums() {
		return a + b;
	}

	String namess() {
		return name;
	}

	public static void main(String[] args) {
		Additions additions = new Additions();

		System.out.println(additions.sums());

		System.out.println(additions.namess());
	}
}
