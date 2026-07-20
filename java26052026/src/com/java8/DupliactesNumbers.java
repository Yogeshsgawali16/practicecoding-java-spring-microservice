package com.java8;

import java.util.*;

public class DupliactesNumbers {

	public static void main(String[] args) {

		List<Integer> l1 = Arrays.asList(1, 2, 3, 45, 5, 2, 4, 45);
		Set<Integer> l2 = new HashSet<Integer>();
		Set<Integer> l3 = new HashSet<Integer>();

		for (int i : l1) {
			if (!l2.add(i)) {
				l3.add(i);

			}
		}
		System.out.println("Dupliacates Numbers " + l3);

	}
}
