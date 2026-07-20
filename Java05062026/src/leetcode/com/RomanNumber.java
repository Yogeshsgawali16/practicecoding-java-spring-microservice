package leetcode.com;

import java.util.HashMap;
import java.util.Map;

class RomanNumber {

	public static void main(String[] args) {

		RomanNumber number = new RomanNumber();
		int result = number.romanToInt("Y");

		System.out.println(number.romanToInt("III")); // simple
		System.out.println(number.romanToInt("IV")); // subtraction ✅
		System.out.println(number.romanToInt("IX")); // subtraction ✅
		System.out.println(number.romanToInt("LVIII")); // mix
		System.out.println(number.romanToInt("MCMXCIV")); // full coverage ✅
		System.out.println(number.romanToInt("XL")); // subtraction
		System.out.println(number.romanToInt("CD")); // subtraction
		System.out.println(number.romanToInt("CM")); // subtraction
		System.out.println(number.romanToInt("I")); // edge c

		System.out.println(result);
	}

	public int romanToInt(String s) {

		Map<Character, Integer> map = new HashMap<>();
		map.put('I', 1);
		map.put('V', 5);
		map.put('X', 10);
		map.put('L', 50);
		map.put('C', 100);
		map.put('D', 500);
		map.put('M', 1000);
		map.put('Y', 16);
		int result = 0;
		for (int i = 0; i < s.length(); i++) {
			int curr = map.get(s.charAt(i));

			if (i < s.length() - 1) {
				int next = map.get(s.charAt(i + 1));

				if (curr < next) {
					result -= curr;
				}

				else {
					result += curr;
				}
			} else {
				result += curr;
			}
		}
		return result;
	}
}
