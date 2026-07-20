package com.example;

import java.util.Arrays;
import java.util.List;

public class ReverseStrings {
	public static void main(String[] args) {

		List<String> l1 = Arrays.asList("Java", "Python", " Golang");
//		l1.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

		l1.stream().map(String::trim).map(s -> s.substring(0, 1).toUpperCase() + s.substring(1))
				.map(s -> new StringBuilder(s).reverse().toString()).forEach(System.out::println);

	}

}
