package com.sample;

public class Searching {

	public static void main(String[] args) {
		int[] a = { 12, 4, 3, 6, 2, 7 };
		int key = 12;
		boolean found = false;
		for (int i = 0; i < a.length; i++) {
			if (a[i] == key) {
				found = true;
				break;

			}

		}
		if (found) {
			System.out.println("item  found ");
		} else {
			System.out.println("item not found");

		}

	}
}