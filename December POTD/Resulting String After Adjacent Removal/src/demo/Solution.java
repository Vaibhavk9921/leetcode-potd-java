package demo;

import java.util.Stack;

public class Solution {
	public String resultingString(String s) {
		Stack<Character> stack = new Stack<>();
		StringBuilder st = new StringBuilder();
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (stack.isEmpty()) {
				stack.push(ch);
			} else if (Math.abs(stack.peek() - ch) == 1 || Math.abs(stack.peek() - ch) == 25) {
				stack.pop();
			} else {
				stack.push(ch);
			}
		}
		while (!stack.isEmpty()) {
			st.append(stack.pop());
		}
		return st.reverse().toString();
	}
}