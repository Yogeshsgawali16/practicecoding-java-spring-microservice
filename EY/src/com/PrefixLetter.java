package com;

public class PrefixLetter {

	public static void main(String[] args) {
		String str[] = { "flight", "flower", "fly" };

		System.out.println(PrefixLetter.longestletter(str));
	}

	public static String longestletter(String[] strs) {

		if (strs == null || strs.length == 0)
			return "";

		String prefix = strs[0];// Starting from this main logic 

		for (int i = 0; i < strs.length; i++) {
			while (strs[i].indexOf(prefix) != 0) {

				prefix = prefix.substring(0, prefix.length() - 1);

			}
		}

		return prefix;// ending 
	}
}
