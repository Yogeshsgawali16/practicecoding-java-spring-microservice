package com.example;

import java.util.*;

public class SecondHighestNumber {

	public static void main(String[] args) {

		List<Integer> l1 = Arrays.asList(1, 3, 4, 5, 6, 7, 454, 3, 2, 123, 453, 23);

		Optional<Integer> l2 = l1.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();

		System.out.println(l2);

	}

}
