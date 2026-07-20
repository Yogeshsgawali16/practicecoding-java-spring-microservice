package com.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Array {

	public static void main(String[] args) {
		int a[] = { 1, 2, 4 };
		System.out.println(Arrays.toString(a));

		List<Integer> l2 = new ArrayList<Integer>();
		l2.add(12);
		l2.add(11);
		l2.add(111);
		l2.remove(1);
		l2.addFirst(222);
		l2.clear();
		System.out.println(l2);
	}
}
