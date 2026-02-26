package com.loops;
//Wap to print divisors or factors of a given number?

import java.util.Scanner;

public class TestLpDemo3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number ");
		int number =sc.nextInt();
		for(int i=1;i<=number;i++) {
			if(number%i==0) {
				System.out.println(i);
			}
			
			
		}
	}
}
