package leetcode;

public class RemovedeuplicateNumbers {

	public static void main(String[] args) {

		RemovedeuplicateNumbers numbers = new RemovedeuplicateNumbers();
		int a[] = { 1, 2, 3, 4, 5, 4, 3, 2 };

		int s = numbers.duplicatenumber(a);
		System.out.println(" Remove Duplicate Numbers " + s);

	}

	public int duplicatenumber(int[] n) {

		if (n.length == 0)
			return 0;

		int k = 1;

		for (int i = 1; i < n.length; i++) {
			if (n[i] != n[i - 1]) {
				n[k] = n[i];
				k++;
			}
		}
		return k;

	}
}
