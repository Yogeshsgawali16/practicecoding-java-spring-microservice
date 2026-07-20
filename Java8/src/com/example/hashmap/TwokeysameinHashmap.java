package com.example.hashmap;

import java.util.HashMap;

public class TwokeysameinHashmap {

	public static void main(String[] args) {

		HashMap<String, Integer> m1 = new HashMap<String, Integer>();
		m1.put("Yogesh", 12);
		m1.put("Yogesh", 2);
		m1.put("Ak", 12);
		System.out.println(m1);
	}
}
