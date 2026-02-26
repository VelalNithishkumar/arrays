package com.sample;

public class MergeArrays {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 3 };
		int arr1[] = { 4, 5, 6, 7 };
		int merge[] = new int[arr.length + arr1.length];
		for (int i = 0; i < arr.length; i++) {
			merge[i] = arr[i];
		}
		for (int i = 0; i < arr1.length; i++) {
			merge[arr.length + i] = arr1[i];
		}
		for (int i = 0; i < merge.length; i++) {
			System.out.println(merge[i] + " ");
		}
	}

}
