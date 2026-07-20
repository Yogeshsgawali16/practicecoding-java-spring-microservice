package leetcode.com;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepatingCharacter {

	public static void main(String[] args) {

		LongestSubstringWithoutRepatingCharacter character = new LongestSubstringWithoutRepatingCharacter();

		int s1 = character.lengthoflogestString("Yogesh");
		System.out.println(s1);

	}

	public int lengthoflogestString(String s) {

		Set<Character> set = new HashSet<Character>();

		int left = 0, max = 0;

		for (int right = 0; right < s.length(); right++) {

			while (set.contains(s.charAt(right))) {
				set.remove(s.charAt(left));
				left++;
			}
			set.add(s.charAt(right));
			max = Math.max(max, right - left + 1);
		}
		return max;

	}

}
