package com.example;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class First_non_Repeat {

	public static void main(String[] args) {

		String s = "swiss";

		Character l1 = s.chars().mapToObj(c -> (char) c).filter(Character::isLetter)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
				
				.entrySet().stream()
				.filter(e -> e.getValue() == 1).map(Map.Entry::getKey).findFirst().orElse(null);
		System.out.println(l1);
	}
}
