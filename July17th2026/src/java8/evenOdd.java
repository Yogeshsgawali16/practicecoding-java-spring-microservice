package java8;

import java.util.Arrays;
import java.util.List;

public class evenOdd {

	public static void main(String[] args) {
		List<Integer> l1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);

		System.out.println(" Even Number ");

		l1.stream().filter(s -> s % 2 == 0).forEach(System.out::println);

		System.out.println(" Odd Number ");

		l1.stream().filter(s -> s % 2 != 0).forEach(System.out::println);

	}
}
