package com.OOP.keywords;

class Keyss {

	int age;
	String name;

	public Keyss(int age, String name) {
		this.age = age;
		this.name = name;
	}

}

public class Key extends Keyss {

	public Key(int age, String name) {
		super(13, "bk");
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		Key obj = new Key(25, "Yogesh"); // ✅ create object
		System.out.println(obj.toString());
	}
}
