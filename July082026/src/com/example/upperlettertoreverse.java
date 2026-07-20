package com.example;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class upperlettertoreverse {

	public static void main(String[] args) {
		List<String> l1 = Arrays.asList("Apple");
		l1.stream().map(s -> s.substring(0, 1).toLowerCase() + s.substring(1)).map(s -> new StringBuilder(s).reverse())

				.forEach(s -> {
					StringBuilder result = new StringBuilder();
					Set<Character> seen = new HashSet<Character>();

					for (char c : s.toString().toCharArray()) {
						if (seen.add(c)) {
							result.append(c);
						}
					}

					System.out.println(result.toString());
				});
		// .forEach(System.out::println);
	}

}
