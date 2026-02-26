package com.loops;

import java.util.Scanner;
//WAP to find the given number is perfect number or not 
//A perfect number is a positive integer that is equal to the sum of its proper 
//divisors exluding it self
//6=1+2+3=6
public class TestLpDemo5 {
	public static void main(String []args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number ");
		int n=sc.nextInt();
		int sum=0;
		
		for (int i=1;i<=n/2;i++) {
			if (n%i==0) {
				sum=sum+i;
			}
			
			
		}if (sum==n) {
			System.out.println("the given number is perfect");
		}else {
			System.out.println("the given number is not perfect");
		}
		
		

	}
}