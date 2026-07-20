package com.staticBlock;

public class createNonstaticVariables {

	int age;
	String name;

	public createNonstaticVariables(int age, String name) {

		this.age = age;
		this.name = name;
	}

	public createNonstaticVariables() {
		System.out.println("Inside the construtor");
	}

	{
		System.out.println(" Inside the non static block ");
	}

	public static void main(String[] args) {

		System.out.println("Inside main method ");

		new createNonstaticVariables();
	}

}
