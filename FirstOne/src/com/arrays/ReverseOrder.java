package com.arrays;

public class ReverseOrder {

	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 4, 5, 1 };

		for (int i = a.length - 1; i >= 0; i--) {
			System.out.println(a[i]);
		}
	}

}
