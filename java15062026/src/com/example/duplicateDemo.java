package com.example;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class duplicateDemo {
	public static void main(String[] args) {

		int[] a = { 1, 2, 3, 4, 2, 2, 1 };

		Map<Integer, Long> map = Arrays.stream(a).boxed()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		map.forEach((k, v) -> {
			if (v > 1) {
				System.out.println(k + " -> " + v);
			}
		});
	}
}
