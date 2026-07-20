package IQVIA;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Concurrency {

	public static void main(String[] args) {
		String a = "Programming {}}][";

		Map<Character, Long> m1 = a.chars().mapToObj(s -> (char) s).filter(Character::isLetter)
				.collect(Collectors.groupingBy(Function.identity(),

						Collectors.counting()));

		System.out.println(m1);
	}

}
