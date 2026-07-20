package com.example;


import java.util.*;

public class ReverseOrderStrings {

	public static void main(String[] args) {

		List<String> l1 = Arrays.asList("Yogeshg");
		// l1.stream().sorted(Collections.reverseOrder()).forEach(System.out::println);

		l1.stream().map(s -> s.substring(0, 1).toLowerCase() + s.substring(1)).map(s -> new StringBuilder(s).reverse())

				.forEach(s -> {
					StringBuilder result = new StringBuilder();

					Set<Character> seen = new HashSet<>();

					for (char c : s.toString().toCharArray()) {
						if (!seen.contains(c)) {
							seen.add(c);
							result.append(c);
						}
					}
					System.out.println(result.toString());
				});

//		

	}
}
