package com;

public class prefix {

	public static void main(String[] args) {
		String str[] = { "hl", "hlk","hlku"};
		System.out.println(prefix.longesting(str));
	}

	public static String longesting(String strs[]) {

		if (strs == null || strs.length == 0)

			return "";
		String prefixstring = strs[0];

		for (int i = 0; i < strs.length; i++) {
			while (strs[i].indexOf(prefixstring) != 0) {
				prefixstring = prefixstring.substring(0, prefixstring.length() - 1);
			}
		}
		return prefixstring;

	}
}
