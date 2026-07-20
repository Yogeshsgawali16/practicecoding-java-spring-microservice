package com.example;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Anagrams {

	public static void main(String[] args) {

		String s = "silent";
		String s1 = "listen";

		Map<Character, Long> m1 = s.chars().mapToObj(c -> (char) c).filter(Character::isLetter)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		Map<Character, Long> m2 = s1.chars().mapToObj(c -> (char) c).filter(Character::isLetter)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		if (m1.equals(m2)) {
			System.out.println("Its anagrms ");
		} else {
			System.out.println("cannot annagrms ");
		}
	}

}
