package LeetCode;

public class balloon {

	public static void main(String[] args) {

		balloon balloon = new balloon();
		int s = balloon.maxNubersofballoon("loonbalxballpoon");
		System.out.println(s);

	}

	public int maxNubersofballoon(String text) {

		int[] frequency = new int[26];

		for (char c : text.toCharArray()) {
			frequency[c - 'a']++;
		}

		int b = frequency['b' - 'a'];
		int a = frequency['a' - 'a'];
		int l = frequency['l' - 'a'] / 2;
		int o = frequency['o' - 'a'] / 2;
		int n = frequency['n' - 'a'];

		return Math.min(Math.min(Math.min(b, a), Math.min(l, o)), n);

	}
}
