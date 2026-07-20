package com.example;

import java.util.Arrays;
import java.util.List;

public class DuplicateRemove {

	public static void main(String[] args) {
		List<String> l3 = Arrays.asList("Java", "Python", "Golang");

	//	l3.stream().map(s -> new StringBuilder(s).reverse()).forEach(System.out::println);

		l3.stream().distinct().map(s -> new StringBuilder(s).reverse().toString()).forEach(System.out::println);

	}
}
