package com.prefix;

public class dummy {

	public static void main(String[] args) {
		String str[] = { "flower", "flight", "fly" };
		System.out.println(dummy.longestprefix(str));
	}

	public static String longestprefix(String strs[]) {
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
