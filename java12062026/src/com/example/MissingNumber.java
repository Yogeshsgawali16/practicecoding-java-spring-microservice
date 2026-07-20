package com.example;

public class MissingNumber {

	public static void main(String[] args) {

		int a[] = { 1, 3, 4, 5, 6, 7, 8, 9, 0, 10 };
		int n = a.length;
		int misnumber = n * (n + 1) / 2;

		int number = 0;
		for (int num : a) {
			number += num;
		}
		int missingnumbers = misnumber - number;

		if (missingnumbers == 0) {
			System.out.println(" No numbers missing ");

		} else {
			System.out.println("Missing number: " + missingnumbers);
		}
	}
}
