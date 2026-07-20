package com.basiclevel;

public class Primenumber {

	public static void main(String[] args) {

		int n = 10;
		boolean isprime = true;

		for (int i = 2; i <= n / 2; i++) {

			if (n % 2 == 0) {
				isprime = false;
				break;
			}
		}
		if (isprime) {
			System.out.println(" Its prime ");
		} else {
			System.out.println("Not prime ");
		}
	}
}
