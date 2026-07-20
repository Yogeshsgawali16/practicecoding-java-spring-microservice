package com.prefix;

public class prefix {

	public static void main(String[] args) {
		String str[] = { "fly", "flower", "flight" };

		System.out.println(prefix.longeststringprefix(str));
	}

	public static String longeststringprefix(String strs[]) {

		if (strs == null || strs.length == 0)
			return "";
		String prefix = strs[0];

		for (int i = 0; i < strs.length; i++) {
			while (strs[i].indexOf(prefix) != 0) {
				prefix = prefix.substring(0, prefix.length() - 1);

			}
		}
		return prefix;
	}
}
