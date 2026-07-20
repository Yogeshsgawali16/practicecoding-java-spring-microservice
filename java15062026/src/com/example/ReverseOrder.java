package com.example;

import java.util.Arrays;
import java.util.List;

public class ReverseOrder {

	public static void main(String[] args) {
		List<String> l2 = Arrays.asList("Java", "Python", "Golang");
		l2.stream().map(s -> new StringBuilder(s).reverse()).forEach(System.out::println);
	}

}
