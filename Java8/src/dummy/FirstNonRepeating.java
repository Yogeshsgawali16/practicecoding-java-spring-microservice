package dummy;

import java.util.*;

public class FirstNonRepeating {

	public static void main(String[] args) {
		String s = "swiss";
		Set<Character> seen = new HashSet<Character>();
		Set<Character> repeated = new HashSet<Character>();

		for (char ch : s.toCharArray()) {
			if (!seen.add(ch)) {
				repeated.add(ch);
			}
		}
		for (char ch : s.toCharArray()) {
			if (!repeated.contains(ch)) {
				System.out.println(ch);
				break;
			}
		}
	}
}
