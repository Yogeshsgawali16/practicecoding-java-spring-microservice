package solidPrinciples.LTM.java8;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class duplicateNumber {

	public static void main(String[] args) {

		List<Integer> l1 = Arrays.asList(1, 3, 4, 4, 5, 6, 4, 3, 1);

//		Set<Integer> s1 = l1.stream().filter(n -> Collections.frequency(l1, n) > 1)
//				.collect(Collectors.toSet());
//		System.out.println(s1);

		Set<Integer> seen = new HashSet<Integer>();

		Set<Integer> s2 = l1.stream().filter(n -> !seen.add(n)).collect(Collectors.toSet());
		System.out.println(s2);

	}

}
