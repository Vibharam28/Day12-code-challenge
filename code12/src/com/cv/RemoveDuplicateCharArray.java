package com.cv;

public class RemoveDuplicateCharArray {
	public static void main(String[] args) {
	        String input = "programming";
	        char[] arr = input.toCharArray();
	        int n = arr.length;
	        int index = 0;

	        for (int i = 0; i < n; i++) {
	            boolean duplicate = false;
	            for (int j = 0; j < index; j++) {
	                if (arr[i] == arr[j]) {
	                    duplicate = true;
	                    break;
	               }
}
	            if (!duplicate) {
	                arr[index++] = arr[i];
	            }
	        }

	        System.out.print("Without Duplicates: ");
	        for (int i = 0; i < index; i++) {
	            System.out.print(arr[i]);
	        }
	    }
}
