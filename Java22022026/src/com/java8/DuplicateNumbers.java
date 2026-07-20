package com.java8;

import java.util.*;

public class DuplicateNumbers {

	public static void main(String[] args) {

		List<Integer> l1 = Arrays.asList(1, 1, 2, 3, 4, 5, 5, 2);
		Set<Integer> l2 = new HashSet<Integer>();

		Set<Integer> l3 = new HashSet<Integer>();

		for (int i : l1) {
			if (!l2.add(i)) {
				l3.add(i);
			}
		}
		System.out.println(l3);

	}

}
