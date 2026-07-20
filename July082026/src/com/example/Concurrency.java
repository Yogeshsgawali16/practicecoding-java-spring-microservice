package com.example;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Concurrency {
	public static void main(String[] args) {

		String s1 = "Hello []{}";

		Map<Character, Long> m1 = s1.chars().mapToObj(s -> (char) s).filter(Character::isLetter)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		System.out.println(m1);
		
	
		
	}

}
