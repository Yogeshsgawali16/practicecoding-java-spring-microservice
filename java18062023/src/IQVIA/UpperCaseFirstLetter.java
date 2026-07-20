package IQVIA;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UpperCaseFirstLetter {

	public static void main(String[] args) {

		List<String> l1 = Arrays.asList("java", "python", "golang");

		l1.stream().map(s -> s.substring(0, 1).toUpperCase() + s.substring(1))// upcase

				.map(s -> new StringBuilder(s).reverse().toString())// reverse string

				.map(s -> s.chars() // Step 4: remove duplicate chars
						.distinct().mapToObj(c -> String.valueOf((char) c)).collect(Collectors.joining()))

				.forEach(System.out::println);

	}
}
