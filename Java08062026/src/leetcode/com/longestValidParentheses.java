package leetcode.com;

import java.util.Stack;

class longestValidParentheses {

	public static void main(String[] args) {

		longestValidParentheses solution = new longestValidParentheses();
		int result = solution.longestValidParentheses("(())))");
		System.out.println(result);
	}

	public int longestValidParentheses(String s) {
		Stack<Integer> stack = new Stack<>();
		stack.push(-1);

		int maxLength = 0;

		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) == '(') {
				stack.push(i);
			} else {
				stack.pop();

				if (stack.isEmpty()) {
					stack.push(i);
				} else {
					maxLength = Math.max(maxLength, i - stack.peek());
				}
			}
		}

		return maxLength;
	}
}