package leetcode.com;

class Total_Wivines_numbers {

	public static void main(String[] args) {
		Total_Wivines_numbers numbers = new Total_Wivines_numbers();

		long num1 = 4848;
		long num2 = 4848;
		long result = numbers.totalWaviness(num1, num2);

//		numbers.dfs(0, 0, 0, 0, 0, null);
		System.out.println(result);
	}

	static class Pair {
		long count, waviness;

		Pair(long c, long w) {
			count = c;
			waviness = w;
		}
	}

	Pair[][][][][] memo;

	public long totalWaviness(long num1, long num2) {
		return solve(num2) - solve(num1 - 1);
	}

	private long solve(long num) {
		if (num < 0)
			return 0;

		char[] digits = String.valueOf(num).toCharArray();
		int n = digits.length;

		memo = new Pair[n][11][11][2][2];

		return dfs(0, 10, 10, 1, 0, digits).waviness;
	}

	private Pair dfs(int pos, int prev2, int prev, int tight, int started, char[] digits) {
		if (pos == digits.length) {
			return new Pair(started == 1 ? 1 : 0, 0);
		}

		if (memo[pos][prev2][prev][tight][started] != null)
			return memo[pos][prev2][prev][tight][started];

		int limit = (tight == 1) ? digits[pos] - '0' : 9;

		long totalCount = 0;
		long totalWaviness = 0;

		for (int d = 0; d <= limit; d++) {

			int newTight = (tight == 1 && d == digits[pos] - '0') ? 1 : 0;

			if (started == 0 && d == 0) {
				Pair p = dfs(pos + 1, 10, 10, newTight, 0, digits);
				totalCount += p.count;
				totalWaviness += p.waviness;
			} else {
				int newPrev2 = prev;
				int newPrev = d;

				long add = 0;

				if (prev2 != 10) {
					if ((prev > prev2 && prev > d) || (prev < prev2 && prev < d)) {
						add = 1;
					}
				}

				Pair p = dfs(pos + 1, newPrev2, newPrev, newTight, 1, digits);

				totalCount += p.count;
				totalWaviness += p.waviness + add * p.count;
			}
		}

		return memo[pos][prev2][prev][tight][started] = new Pair(totalCount, totalWaviness);
	}
}