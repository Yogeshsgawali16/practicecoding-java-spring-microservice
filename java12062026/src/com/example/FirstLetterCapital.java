package com.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FirstLetterCapital {

	public static void main(String[] args) {

		List<String> l1 = Arrays.asList("java", "python", "javascript");
		List<String> l2 = l1.stream().map(s -> s.substring(0, 1).toUpperCase() + s.substring(1))
				.collect(Collectors.toList());
		System.out.println(l2);

	}

}
