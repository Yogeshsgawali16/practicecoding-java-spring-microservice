package com.example;

import java.util.Arrays;
import java.util.List;

public class firstletterUpcase {
	public static void main(String[] args) {
		List<String> l1 = Arrays.asList("java", "python", "golang");

		l1.stream().map(s -> s.substring(0, 1).toUpperCase() + s.substring(1)).forEach(System.out::println);
	}

}
