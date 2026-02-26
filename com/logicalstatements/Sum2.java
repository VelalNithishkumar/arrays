package com.logicalstatements;

import java.util.Scanner;

public class Sum2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number ");
		int n = sc.nextInt();
		System.out.println("main method started");
		Sum2 ln =new Sum2();
		int result=ln.adding(n);
	}

 int 	adding(int n) {
	int sum=0;
	while (n!=0) {
		int r=n%10;
		n=n/10;
		sum=sum+r;
	}
		System.out.println(sum);
		return sum;
		
	}

}