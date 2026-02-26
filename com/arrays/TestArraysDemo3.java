package com.arrays;

//wap to print values in a reverse order
public class TestArraysDemo3 {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 45 };
//		for (int i = arr.length - 1; i > 0; i--) {
//			System.out.println(arr[i]);}
		
		for (int i=arr.length-1;i>=0;i--) {
			System.out.println(arr[i]);
			
		}
	}
}