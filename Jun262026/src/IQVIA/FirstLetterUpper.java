package IQVIA;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class FirstLetterUpper {

	public static void main(String[] args) {
		List<String> l1 = Arrays.asList("java", "python", "golang");

		l1.stream()
				// Step 1: Capitalize
				.map(s -> s.substring(0, 1).toUpperCase() + s.substring(1))

				// Step 2: Reverse
				.map(s -> new StringBuilder(s).reverse().toString())

				// Step 3 + 4: Remove duplicates using forEach & print
				.forEach(s -> {
					StringBuilder result = new StringBuilder();
					Set<Character> seen = new LinkedHashSet<>();

					s.chars().forEach(c -> {
						if (seen.add((char) c)) {
							result.append((char) c);
						}
					});

					System.out.println(result.toString());
				});
	}
}