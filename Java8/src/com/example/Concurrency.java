package com.example;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Concurrency {
	public static void main(String[] args) {

		String s1 = "Yogesh ! {}, []";

		Map<Character, Long> l1 = s1.chars().mapToObj(c -> (char) c).filter(Character::isLetter)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		System.out.println(l1);

	}

}
