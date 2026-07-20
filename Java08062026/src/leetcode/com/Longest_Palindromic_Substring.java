package leetcode.com;

class Longest_Palindromic_Substring {

	public static void main(String[] args) {

		Longest_Palindromic_Substring obj = new Longest_Palindromic_Substring();

		// ✅ Test expandFromCenter
		int length = obj.expandFromCenter("babad", 2, 3);
		System.out.println("Length: " + length);

		// ✅ Test main method
		String result = obj.longestPalindrome("babad");
		System.out.println("Longest Palindrome: " + result);
	}

	public String longestPalindrome(String s) {
		if (s == null || s.length() < 1)
			return "";

		int start = 0, end = 0;

		for (int i = 0; i < s.length(); i++) {

			int len1 = expandFromCenter(s, i, i); // odd
			int len2 = expandFromCenter(s, i, i + 1); // even

			int len = Math.max(len1, len2);

			if (len > end - start) {
				start = i - (len - 1) / 2;
				end = i + len / 2;
			}
		}

		return s.substring(start, end + 1);
	}

	private int expandFromCenter(String s, int left, int right) {
		while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
			left--;
			right++;
		}

		return right - left - 1;
	}
}