package com.arrays;

public class MaxElements {

	public static void main(String[] args) {
		int a[] = { 1, 3, 55, 33, 22, 44 };

		int max = a[0];
		for (int i = 1; i < a.length; i++) {
			if (a[i] > max) {
				max = a[i];
			}

		}
		System.out.println("Max Elements " + max);
	}
}