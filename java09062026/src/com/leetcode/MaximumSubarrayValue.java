package com.leetcode;

public class MaximumSubarrayValue {

	public static void main(String[] args) {

		MaximumSubarrayValue maximumSubarrayValue = new MaximumSubarrayValue();
		long result = maximumSubarrayValue.maxtotalvalue(new int[] { 2, 3, 4, 5 }, 4);
		System.out.println(result);
	}

	public long maxtotalvalue(int[] nums, int k) {
		int min = Integer.MAX_VALUE;
		int max = Integer.MIN_VALUE;

		for (int num : nums) {
			min = Math.min(min, num);
			max = Math.max(max, num);
		}
		return (long) k * (max - min);
	}
}
