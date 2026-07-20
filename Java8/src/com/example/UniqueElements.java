package com.example;

import java.util.*;

public class UniqueElements {

	public static void main(String[] args) {
		List<Integer> l1 = Arrays.asList(1, 2, 3, 4, 5, 5, 6, 6, 7, 2, 1, 3, 4, 5, 6, 4);

		List<Integer> l2 = new ArrayList<Integer>();

		for (Integer integer : l1) {

			if (!l2.contains(integer)) {

				l2.add(integer);
			}
		}
		System.out.println("UniqueList " + l2);

		l1.stream().distinct().forEach(System.out::println);

	}

}
