package com.exceptions.example;

public class throwthrows {
	public static void main(String[] args) {
		int age = 20;
		if (age < 18) {
			throw new ArithmeticException("Not eligible to vote");
		} else {
			System.out.println("Valid Age " + age);
		}
	}
}