package com.sample;

public class Searching2 {

	public static void main(String[] args) {

		int[] a = { 12, 4, 3, 6, 2, 7 };
		int key = 12;
		boolean found =false;
		int i=0;
		
		while (i < a.length) {
			if (a[i] == key) {
				found = true;
				break;
			}
			i++;
		}
			if(found) {
				System.out.println("item found");
				
			}
			else {
				System.out.println("not found");
			}
		}}