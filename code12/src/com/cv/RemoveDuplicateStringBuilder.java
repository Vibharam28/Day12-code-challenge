package com.cv;

public class RemoveDuplicateStringBuilder {
	public static void main(String[] args) {
		String input = "programming";
		StringBuilder result = new StringBuilder();
		boolean[] seen = new boolean[256]; // ASCII

		for (char ch : input.toCharArray()) {
			if (!seen[ch]) {
				result.append(ch);
				seen[ch] = true;
			}
		}

		System.out.println("Original: " + input);
		System.out.println("Without Duplicates: " + result);
	}
}
