package IQVIA;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Concuurency {

	public static void main(String[] args) {
		String s = " Yohgesh hdjak{} []";

		Map<Character, Long> l1 = s.chars().mapToObj(c -> (char) c).filter(Character::isLetter)
				.collect(Collectors.groupingBy(Function.identity(),

						Collectors.counting()));
		System.out.println(l1);
	}
}
