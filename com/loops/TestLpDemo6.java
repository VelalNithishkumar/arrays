package com.loops;

import java.util.Scanner;

//WAP to find the given number is perfect number or not in method 
//A perfect number is a positive integer that is equal to the sum of its proper 
//divisors exluding it self
//6=1+2+3=6
public class TestLpDemo6 {
	static boolean Isperfect(int n) {
		int sum=0;
		boolean status=false;
		for (int i=1;i<=n/2;i++) {
			if(n%i==0) {
				sum=sum+i;
			}
			}
			if(sum==n) {
				status=true;
			}
			return status;
			
			
			
	}		
	
public static void main (String[]args) {
	Scanner sc =new Scanner(System.in);
	System.out.println("enter a number ");
	int n =sc.nextInt();
	boolean status=Isperfect(n);
	if(status) {
		System.out.println("the given number is perfect");
		
	}
	if(!status) {
		System.out.println("the given number is not a perfect number ");
	}
}
}