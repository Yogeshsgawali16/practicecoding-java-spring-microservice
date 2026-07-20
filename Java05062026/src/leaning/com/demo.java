package leaning.com;

import java.util.HashMap;
import java.util.Map;

//LongestSubstringWithoutRepatingCharacter
public class demo {

	public static void main(String[] args) {
		demo d1 = new demo();
//		int d2 = d1.LongestSubstringWithoutRepatingCharacter("ABCABC");
//		System.out.println(d2);
		System.out.println(d1.LongestSubstringWithoutRepatingCharacter("ABCABC"));

	}

	public int LongestSubstringWithoutRepatingCharacter(String s) {

		Map<Character, Integer> s1 = new HashMap<>();

		int right = 0, left = 0, max = 0;

		for (right = 0; right < s.length(); right++) {

			char current = s.charAt(right);

			if (s1.containsKey(current)) {
				left = Math.max(left, s1.get(current) + 1);
			}

			s1.put(current, right);
			max = Math.max(max, right - left + 1);

		}

		return max;
	}
}
