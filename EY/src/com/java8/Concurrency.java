package com.java8;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Concurrency {

	public static void main(String[] args) {
		String s = "hjhdj []{}";

		Map<Character, Long> m1 = s.chars().mapToObj(c -> (char) c).filter(Character::isLetter).collect(Collectors

				.groupingBy(Function.identity(), Collectors.counting()));

		System.out.println(m1);
	}

}
