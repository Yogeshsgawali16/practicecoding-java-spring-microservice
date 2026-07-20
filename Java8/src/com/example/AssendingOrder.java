package com.example;

import java.util.Arrays;
import java.util.List;

public class AssendingOrder {

	public static void main(String[] args) {

		List<Integer> l1 = Arrays.asList(109, 21, 2334, 112, 22, 3, 11);

		l1.stream().sorted().forEach(System.out::println);

	}
}
