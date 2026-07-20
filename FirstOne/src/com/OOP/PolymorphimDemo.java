package com.OOP;

public class PolymorphimDemo {

	int id;
	String name;
	String lname;

	public void show(int id, String name) {
		this.id = id;
		this.name = name;
		System.out.println("Hello ");
	}

	public void show(int id, String name, String lname) {
		this.id = id;
		this.name = name;
		this.lname = lname;
		System.out.println("Hello lname ");
	}

	public static void main(String[] args) {
		PolymorphimDemo demo = new PolymorphimDemo();
		demo.show(1, "Yogesh");
		demo.show(2, "Ak", "Gawali");

		System.out.println(demo);
	}
}
