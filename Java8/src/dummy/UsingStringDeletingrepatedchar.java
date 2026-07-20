package dummy;

import java.util.*;

public class UsingStringDeletingrepatedchar {

	public static void main(String[] args) {
		String s = "swissswyo";

		StringBuilder result = new StringBuilder();

		Set<Character> seen = new HashSet<>();

		for (char c : s.toString().toCharArray()) {

			if (!seen.contains(c)) {
				seen.add(c);
				result.append(c);
			}

		}
		System.out.println(result.toString());
	}
}
