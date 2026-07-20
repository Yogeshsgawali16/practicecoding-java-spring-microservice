package com.prefix;

public class dm {

	private static String longeststingprefix(String[] strs) {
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

	public static void main(String[] args) {
		try {

			String str[] = { "fly", "flight", "lower", };
			String result = longeststingprefix(str);
			System.out.println(result);

			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(" Excepetion occuresd " + e.getMessage());
		}

	}

}
