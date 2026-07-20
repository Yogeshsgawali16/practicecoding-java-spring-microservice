package com.Lamdha;

interface Abc {
	void xyz(int x, int y);
}

public class LamdhaDemo {

	public static void main(String[] args) {

		Abc abc = (int a, int b) -> System.out.println(a + b);
		abc.xyz(10, 20);
		System.out.println(abc);
	}
}
