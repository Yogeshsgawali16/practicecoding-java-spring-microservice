package com.example;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReverseOrder {
	public static void main(String[] args) {

		List<Integer> l1 = Arrays.asList(109, 21, 2334, 112, 22, 3, 11);

		l1.stream().sorted(Collections.reverseOrder()).forEach(System.out::println);

		l1.stream().map(s -> new StringBuilder(s).reverse()).forEach(System.out::println);

	}

}
