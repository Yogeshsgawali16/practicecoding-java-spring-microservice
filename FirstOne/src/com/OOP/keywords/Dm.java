package com.OOP.keywords;

public class Dm {
	int age;
	String name;

	String Showdetails() {

		return name;
	}

	int ShowAge() {
		return age;
	}

	public static void main(String[] args) {
		Dm dm = new Dm();
		dm.name = "Yogesh";
		dm.age = 28;
		System.out.println(dm.Showdetails());
		System.out.println(dm.ShowAge());
	}

}
