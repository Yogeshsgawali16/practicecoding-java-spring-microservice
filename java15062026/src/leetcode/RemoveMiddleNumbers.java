package leetcode;

public class RemoveMiddleNumbers {

	public static void main(String[] args) {
		int a[] = { 2, 1 };

		int n = a.length;

		int mid = n / 2;

		for (int i = 0; i < n; i++) {
			if (i == mid)
				continue;
			System.out.print(a[i] + " ");
		}
	}
}
