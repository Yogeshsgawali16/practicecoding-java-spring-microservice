package com;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Angrms {

	public static void main(String[] args) {
		String s1 = "listen";
		String s2 = "silent";

		Map<Character, Long> m1 = s1.chars().mapToObj(s -> (char) s)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		Map<Character, Long> m2 = s2.chars().mapToObj(s -> (char) s)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		if (m1.equals(m2)) {
			System.out.println(" Its Anagrms ");
		} else {
			System.out.println(" Not ");
		}

	}

}
