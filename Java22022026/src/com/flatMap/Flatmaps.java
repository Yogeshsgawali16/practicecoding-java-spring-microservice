package com.flatMap;

import java.util.*;

public class Flatmaps {

	public static void main(String[] args) {

		// output 1,2,3,4,5,6

		List<List<Integer>> l1 = Arrays.asList(Arrays.asList(1, 3), Arrays.asList(4, 2), Arrays.asList(5, 6));

		l1.stream().flatMap(l -> l.stream()).sorted().forEach(System.out::println);

	}
}
