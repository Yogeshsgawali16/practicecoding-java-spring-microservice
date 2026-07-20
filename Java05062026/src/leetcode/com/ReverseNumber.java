package leetcode.com;

public class ReverseNumber {

	public static void main(String[] args) {
		ReverseNumber number = new ReverseNumber();
		System.out.println(number.reverseNumber(16081997));

		System.out.println(number.reverseNumber(123)); // normal
		System.out.println(number.reverseNumber(-123)); // negative
		System.out.println(number.reverseNumber(120)); // zero ending
		System.out.println(number.reverseNumber(1534236469)); // overflow ✅ important

	}

	public int reverseNumber(int n) {

		int rev = 0;
		while (n != 0) {
			int digit = n % 10;

			n = n / 10;

			if (rev > Integer.MAX_VALUE / 10 || rev < Integer.MIN_VALUE) {
				return 0;
			}
			rev = rev * 10 + digit;
		}

		return rev;

	}
}
