package IQVIA.account;

import java.util.Arrays;
import java.util.List;

public class Demo {

	public static void main(String[] args) {
		List<String> l1 = Arrays.asList("java", "python", "golang");

		l1.stream().map(s -> s.substring(0, 1).toUpperCase()

				+ s.substring(1)).map(s -> new StringBuilder(s).reverse().toString())

				.map(s -> s.chars().distinct().collect(StringBuilder::new, StringBuilder::appendCodePoint,
						StringBuilder::append))

				.forEach(System.out::println);

	}
}
