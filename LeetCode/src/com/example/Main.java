package com.example;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		// Example: reading integer
		int n = scanner.nextInt();

		// Example: reading array input
		int[] nums1 = new int[n];
		for (int i = 0; i < n; i++) {
			nums1[i] = scanner.nextInt();
		}

		int[] nums2 = new int[n];
		for (int i = 0; i < n; i++) {
			nums2[i] = scanner.nextInt();
		}

		// Call your function
		Solution sol = new Solution();
		int result = sol.getCommon(nums1, nums2);

		System.out.println(result);

		scanner.close();
	}
}

class Solution {
	public int getCommon(int[] nums1, int[] nums2) {
		int i = 0, j = 0;

		while (i < nums1.length && j < nums2.length) {
			if (nums1[i] == nums2[j])
				return nums1[i];
			else if (nums1[i] < nums2[j])
				i++;
			else
				j++;
		}

		return -1;
	}
}