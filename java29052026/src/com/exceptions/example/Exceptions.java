package com.exceptions.example;

public class Exceptions {

	public static void main(String[] args) {

		int a = 10;
		int b = 0;

		try {
			int c = a / b;
			System.out.println(c);
		} catch (ArithmeticException e) {
			System.out.println("Cannot divide by zero");
			System.out.println(e.getMessage());
			System.out.println(e.getLocalizedMessage());
		} catch (Exception e) {
			System.out.println("Some other exception occurred");

		} finally {
			System.out.println("finally block");
		}
	}
}