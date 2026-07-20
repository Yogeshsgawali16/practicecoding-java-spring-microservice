package com.example;

interface ABC {
	void shows(int x, int y);

	static void showss(int q, int w) {
		System.out.println("static 3 " + q * w);
	}

	static void showssssss(int q, int w) {
		System.out.println("static 0 " + q % w);
	}

	static void showsssss(int q, int w) {
		System.out.println("static 1 " + q / w);
	}

	static void showssss(int q, int w) {
		System.out.println("static 2 " + q + w);
	}

	default void showab(int q, int w) {
		System.out.println("Default " + q * w);
	}

}

public class FunctionalInterface {
	public static void main(String[] args) {
		ABC abc = (a, b) -> System.out.println(a + b);

		abc.shows(11, 220);
		abc.shows(11, 220);

		ABC.showss(2, 10);
		ABC.showssss(4, 30);
		ABC.showssssss(22, 10);
		abc.showab(11, 20);

	}

}
