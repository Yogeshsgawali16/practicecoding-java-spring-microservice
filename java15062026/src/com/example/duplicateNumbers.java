package com.example;

import java.util.HashMap;

public class duplicateNumbers {
	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 2, 2, 1 };

		HashMap<Integer, Integer> l1 = new HashMap<Integer, Integer>();

		for (int num : a) {
			if (l1.containsKey(num)) {
				l1.put(num, l1.get(num) + 1);
			} else {
				l1.put(num, 1);
			}
		}
		for (int key : l1.keySet()) {
			if (l1.get(key) > 1) {
				System.out.println("Duplicaate numbers " + key);
				System.out.println("Countes numbers " + l1.get(key));

			}
		}
	}

}
