package com.example;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class missingNumbers {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 4, 5, 6, 7, 8, 9, 0 };

		Set<Integer> l1 = Arrays.stream(arr).boxed().collect(Collectors.toSet());

		int missingNumber = IntStream.rangeClosed(0, 9).filter(i -> !l1.contains(i)).findFirst().orElse(-9);

		System.out.println(missingNumber);

		int missing = IntStream.rangeClosed(0, 9).sum() - Arrays.stream(arr).sum();

		System.out.println("Missing numbers " + missing);

	}
}
