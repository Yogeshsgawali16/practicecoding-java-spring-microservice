package leetcode.com;

public class Interger_Roman {
	public static void main(String[] args) {
		Interger_Roman interger_Roman = new Interger_Roman();
		String result = interger_Roman.intToRoman(1);
		System.out.println(result);

	}

	public String intToRoman(int num) {
		int[] values = { 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1 };

		String[] symbols = { "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I" };

		StringBuilder result = new StringBuilder();

		for (int i = 0; i < values.length; i++) {
			while (num >= values[i]) {
				result.append(symbols[i]);
				num -= values[i];
			}
		}

		return result.toString();
	}
}
