package com.loops;

import java.util.Scanner;

//wap to print factors of given number in a method 
public class TestLpDemo4 {
	static void  findFactors(int n) {
		for (int i=1;i<=n;i++) {
			if(n%i==0) {
				
				System.out.println(i);
			}
			
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		findFactors(n);
	}
}