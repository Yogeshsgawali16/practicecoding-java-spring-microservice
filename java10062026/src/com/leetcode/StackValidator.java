package com.leetcode;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class StackValidator {
	public static void main(String[] args) {

		StackValidator stackValidator = new StackValidator();

		System.out.println(stackValidator.isvalid("()")); // true
		System.out.println(stackValidator.isvalid("[]")); // true
		System.out.println(stackValidator.isvalid("({[]})")); // tru

	}

	public boolean isvalid(String s) {

		Stack<Character> s1 = new Stack<>();
		Map<Character, Character> m2 = new HashMap<>();

		m2.put(')', '(');
		m2.put('}', '{');
		m2.put(']', '[');
		m2.put('>', '<');

		for (char c : s.toCharArray()) {
			if (m2.containsKey(c)) {
				if (s1.isEmpty() || s1.pop() != m2.get(c)) {
					return false;
				}
			} else {
				s1.push(c);
			}
		}
		return s1.isEmpty();
	}

}
