package dummy;

import java.util.*;

public class DeleteRepeadingCharacterusingList {
	public static void main(String[] args) {
		List<String> l1 = Arrays.asList("swissswyo");

		l1.stream().forEach(s -> {
			StringBuilder result = new StringBuilder();
			Set<Character> seen = new HashSet<Character>();

			for (char c : s.toCharArray()) {
				if (!seen.contains(c)) {
					seen.add(c);
					result.append(c);
				}

			}
			System.out.println(result.toString());
		});
	}

}
