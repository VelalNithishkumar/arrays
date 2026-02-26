package com.arrays;

//Write a java programm to print maximum and minimum numbers
public class TestArraysDemo5 {

	public static void main(String[] args) {
		int[] num = { 121, 43, 54, 56, 4, 6, 999, 3, -9 };
		int min = num[0];
		int max = num[0];
//		for (int i=0;i<num.length;i++) {
//			if(num[i]<min) {
//				min=num[i];
//				if(num[i]>max) {
//					max=num[i];
//				}
//			}
//		}

   for (int a :num) {
	   if(a<min) {
		   min=a;
	   }else if (a>max) {
		   max=a;
	   }
	   
	   }System.out.println(min);
	   System.out.println(max);
	   
   }
		
	}