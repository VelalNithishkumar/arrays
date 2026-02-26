package com.loops;

import java.util.Scanner;

//wap to print even numbers &odd numbers using if from 0 to 100.?
public class TestLpDemo2 {

public static void main (String[]args) {
	System.out.println("main method started ");
	System.out.println("Even numbers");
	for (int i=0;i<=100;i++) {
		if(i%2==0) {
			System.out.println(i+" ");
		}
		
	}
	System.out.println("odd numbers ");
	for (int i=0;i<=100;i++) {
		if(i%2==1) {
			System.out.println(i+" ");
		}
		
	}
	}
}