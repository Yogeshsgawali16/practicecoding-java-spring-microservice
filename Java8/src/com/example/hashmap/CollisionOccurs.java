package com.example.hashmap;

import java.util.*;

public class CollisionOccurs {

	public static void main(String[] args) {

		String s1 = "AB";
		String s2 = "EB";
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());

		HashMap<String, Integer> l1 = new HashMap<String, Integer>();
		l1.put(s1, 1);
		l1.put(s2, 2);
		System.out.println(l1.hashCode());

	}

}
