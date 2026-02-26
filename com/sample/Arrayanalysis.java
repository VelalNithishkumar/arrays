package com.sample;

import java.util.Arrays;

public class Arrayanalysis {

	public static void main(String[] args) {
		int arr[] = { 1, 3, 2, 5, 6, 7, 3, 4, 9, 3, 4, 2, 6, };
		int maxcount = 0;
		int mostrepeated = arr[0];
		for (int i = 0; i < arr.length; i++) {
			int count = 0;
			for (int j = 0; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;

				}
			}
			if (count > maxcount) {
				maxcount = count;
				mostrepeated = arr[i];

			}
		}
		Arrays.sort(arr);
		
		int secondmin=arr[1];
		for (int i=1;i<arr.length;i++) {
			if (arr[i] !=arr[0]) {
				secondmin=arr[i];
				break;
				
			}
			
		}
		int secondmax=arr[arr.length-2]; 
		for (int i=arr.length-2;i>=0;i--) {
			if (arr[i] !=arr[arr.length-1]) {
				secondmax=arr[i];
				break;
			}
		}
		System.out.println("mostrepeated number "+mostrepeated);
		System.out.println("second maximum number "+secondmax);
		System.out.println("second minimum"+secondmin);
			
		
	}

}
