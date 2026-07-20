package com.example;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Frequency {

	public static void main(String[] args) {

		String s1 = "Hhhhhello";
		Map<Character, Long> m1 = s1.chars().mapToObj(s -> (char) s)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(m1);

	}
}
