package com.HashMapConcurrentHashmap;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashmapDemo {
	public static void main(String[] args) {
		ConcurrentHashMap<Integer, String> c1 = new ConcurrentHashMap<>();

		try {
			c1.put(1, "Yogesh");
			c1.put(1, "kj");
			c1.put(2, null);
//			c1.put(null, "Yogesh");
//			c1.put(null, null);
			System.out.println(c1);

		} catch (NullPointerException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	}

}
