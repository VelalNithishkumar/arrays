package com.arrays;

public class TestArrayDemo6 {

	public static void main(String[] args) {
		int[] arr = { 22,35,23,15,20,30,11,12,39,38};
		int target = 58;
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] + arr[i] == target) {
					System.out.println(arr[i] + " " + arr[j]);

				}

			}

		}

	}
}