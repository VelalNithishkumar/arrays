package com.operators;

import java.util.Scanner;
//arthematic operators:+-*/%
public class TestOpDemo1 {
	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
         
		System.out.println("enter a number:");
		int a=sc.nextInt();
		System.out.println("Enter b number");
		int b=sc.nextInt();
		sc.close();
		System.out.println("Sum:"+a+b);
		System.out.println("Sum with bodmas :"+(a+b));
//		  the operator(-) is undefined for the arguments types  String, int 
		System.out.println("Differnce:"+(a-b));
		System.out.println("Product of two numbers :"+a*b);
		System.out.println("Quotient of two numbers"+a/b);
		System.out.println("Reminder of two numbers :"+a%b);
	}

}
