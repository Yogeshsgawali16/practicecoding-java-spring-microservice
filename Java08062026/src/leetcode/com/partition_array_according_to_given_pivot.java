
package leetcode.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//partition_array_according_to_given_pivot

public class partition_array_according_to_given_pivot {

	public int[] pivotArray(int[] nums, int pivot) {
		List<Integer> less = new ArrayList<Integer>();
		List<Integer> equal = new ArrayList<Integer>();
		List<Integer> greater = new ArrayList<Integer>();
		for (int num : nums) {
			if (num < pivot) {
				less.add(num);

			} else if (num == pivot) {
				equal.add(num);
			} else {
				greater.add(num);
			}
		}

		int index = 0;
		for (int num : less) {
			nums[index++] = num;

		}
		for (int num : equal) {
			nums[index++] = num;
		}
		for (int num : greater) {
			nums[index++] = num;
		}
		return nums;
	}

	public static void main(String[] args) {
		partition_array_according_to_given_pivot according_to_given_pivot = new partition_array_according_to_given_pivot();

		int[] nums = { 9, 12, 5, 10, 14, 3, 10 };
		int pivot = 10;

		int[] result = according_to_given_pivot.pivotArray(nums, pivot);
		// according_to_given_pivot.pivotArray(nums, pivot);
		// System.out.println(result.toString());
		System.err.println(Arrays.toString(result));
	}
}
