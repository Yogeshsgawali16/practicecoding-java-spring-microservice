package com.occurency;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class occurencyString {

	public static void main(String[] args) {
		String s = "Hello yogesh [],";

		Map<Character, Long> l1 = s.chars().mapToObj(c -> (char) c).filter(Character::isLetter)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		System.out.println(l1);
	}

}
