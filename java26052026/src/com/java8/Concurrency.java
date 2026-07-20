package com.java8;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Concurrency {

	public static void main(String[] args) {

		String s1String = "Hello {},[]1 ,23,4";

		Map<Character, Long> l1 = s1String.chars().mapToObj(m -> (char) m).filter(Character::isLetter)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		System.out.println(l1);
	}
}
