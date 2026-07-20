package com.example;

import java.util.Arrays;
import java.util.List;

public class startwithA {

	public static void main(String[] args) {
		List<String> l1 = Arrays.asList("Apple", "Bannan", "Cat", "appo");

		l1.stream().map(s -> s.startsWith("A")).forEach(System.out::println);
	}
}
