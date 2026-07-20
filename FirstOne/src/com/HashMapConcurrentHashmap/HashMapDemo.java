package com.HashMapConcurrentHashmap;

import java.util.HashMap;

public class HashMapDemo {

	public static void main(String[] args) {

		@SuppressWarnings("rawtypes")
		HashMap<Comparable, Comparable> m = new HashMap<>();
		m.put(1, "baba");
		m.put(1, "baba");
		m.put(null, null);
		m.put(null, null);
		m.put(null, null);
		m.put(null, "ababa");
		m.put(3, "ababa");
		m.put(2, null);
		m.put("Yogesh", 2);

		System.out.println(m);
	}

}
