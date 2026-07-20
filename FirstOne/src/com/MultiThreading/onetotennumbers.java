package com.MultiThreading;

public class onetotennumbers {
	public static void main(String[] args) {
		onetotennumbers onetotennumbers = new onetotennumbers();
		onetotennumbers.numbers();
	}

	void numbers() {
		for (int i = 1; i <= 10; i++) {
			if (i % 2 == 0) {
				System.out.println(i);
			} else {
				System.out.println("Odd " + i);
			}

		}
	}

}
