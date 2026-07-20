
package com.streamAPI;

import java.util.stream.Collectors;

public class ReverseString {
	public static void main(String[] args) {
		String s = "Yogesh";

		String reversed = s.chars().mapToObj(c -> (char) c)
				.collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
					java.util.Collections.reverse(list);
					return list.stream().map(String::valueOf).collect(Collectors.joining());
				}));

		System.out.println(reversed);
	}

}
