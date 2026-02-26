package com.logicalstatements;

import java.util.Scanner;

public class New {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();
		New ln = new New();
		ln.sumof( n);
		
         ln.nithish(66,33);
	}

	int sumof(int n) {
		int sum = 0;
		while (n != 0) {
			int r = n % 10;
			n = n / 10;
			sum = sum + r;
		}
		System.out.println(sum);
		return sum;
		
	}
	void nithish (int a ,int b) {
		
		System.out.println("print "+(a+b));
	}
}