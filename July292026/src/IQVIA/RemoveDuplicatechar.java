package IQVIA;

import java.util.*;

public class RemoveDuplicatechar {

	public static void main(String[] args) {
		String s = "programming";

		Set<Character> seen = new HashSet<Character>();

		StringBuilder result = new StringBuilder();

		s.chars().mapToObj(c -> (char) c).forEach(c -> {
			if (!seen.contains(c)) {
				seen.add(c);
				result.append(c);
			}
		});
		System.out.println(result.toString());

	}

}
