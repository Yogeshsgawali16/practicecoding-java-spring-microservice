package com.basiclevel;

public class primemultinumbers {

	public static void main(String[] args) {

		int count = 0;
		int num = 2;
		while (count < 10) {

			boolean isprime = true;

			for (int i = 2; i <= num / 2; i++) {

				if (num % i == 0) {
					isprime = false;
					break;
				}
			}

			if (isprime) {
				System.out.println(num + " ");
				count++;
			}
			num++;
		}

	}

}
