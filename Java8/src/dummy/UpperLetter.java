package dummy;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UpperLetter {

	public static void main(String[] args) {

		List<String> l1 = Arrays.asList("Java");
		l1.stream().map(s -> s.substring(0, 1).toUpperCase() + s.substring(1)).map(s -> new StringBuilder(s).reverse())

				.forEach(s -> {
					StringBuilder result = new StringBuilder();
					Set<Character> seen = new HashSet<Character>();

					for (char c : s.toString().toCharArray()) {
						if (!seen.contains(c)) {
							seen.add(c);
							result.append(c);
						}
					}
					System.out.println(result.toString());
				});

	}

}
