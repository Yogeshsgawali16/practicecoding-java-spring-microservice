package com.MultiThreading;

public class Singlethread {

	public static void main(String[] args) {
		Singlethread singlethread = new Singlethread();
		singlethread.printnumbers();

		for (int j = 1; j <= 200; j++) {
			System.out.print("j : " + j + "\t");

		}
	}

	void printnumbers() {
		for (int i = 1; i <= 200; i++) {

			System.out.print(" i : " + i + "\t");
		}
	}

}
