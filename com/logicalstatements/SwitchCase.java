package com.logicalstatements;

import java.util.Scanner;

public class SwitchCase {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number ");
		int a =sc.nextInt();
		System.out.println("enter b number ");
		int b =sc.nextInt();
		System.out.println("enter a symbol +*-");
		String symbol=sc.next();
		
		
		
		switch(symbol) {
		case "+":System.out.println("in addition ");
		System.out.println(a+b);
		
		case "-":System.out.println("in subtraction");
		System.out.println(a-b);
		
		}
	}

}
