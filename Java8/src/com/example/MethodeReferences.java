package com.example;

import java.util.*;

public class MethodeReferences {

	public static void main(String[] args) {
		List<String> l1 = Arrays.asList("Yogesh");

		l1.stream().forEach(System.out::println);
	}
}
