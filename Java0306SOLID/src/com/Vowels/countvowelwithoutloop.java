package com.Vowels;

public class countvowelwithoutloop {

	static void main() {
		String str = " hello world";

		long count = str.chars().filter(c -> "aeiou".indexOf(c) != -1).count();
		System.out.println(" Vowel Counts " + count);
	}

	public static void main(String[] args) {

		countvowelwithoutloop.main();
	}
}
