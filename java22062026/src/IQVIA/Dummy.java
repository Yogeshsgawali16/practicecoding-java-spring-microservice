package IQVIA;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Dummy {

	public static void main(String[] args) {
		List<String> l1 = Arrays.asList("java", "python", "golang");

		l1.stream()
				// Step 1: Capitalize first letter
				.map(s -> s.substring(0, 1).toUpperCase() + s.substring(1))

				// Step 2: Reverse string
				// .map(s -> new StringBuilder(s).reverse().toString())

				// Step 3: Remove duplicate characters (preserve order)
				// .map(s -> s.chars().distinct().mapToObj(c -> String.valueOf((char)
				// c)).collect(Collectors.joining()))

				.forEach(s -> {
					StringBuilder result = new StringBuilder();
					Set<Character> seen = new LinkedHashSet<>();

					for (char c : s.toCharArray()) {
						if (!seen.add(c)) {
							result.append(c);
						}
					}
					System.out.println(result.toString());

				});

	}

}
