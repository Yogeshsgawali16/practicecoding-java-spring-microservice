package com.example;

import java.util.Map;

import java.util.function.Function;
import java.util.stream.Collectors;

public class CharacterFrequencyCounting {

	public static void main(String[] args) {

		String str = "Hello Yogesh [] {}/";
		Map<Character, Long> l1 = str.chars().mapToObj(s -> (char) s).filter(Character::isLetter)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		System.out.println(l1);

	}
}
