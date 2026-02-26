package com.languagefundamentals.Methods;

//no return type with arguments


import java.util.Scanner;

public class TestMethodsDemo3 {

	public static void main(String[] args) {
		TestMethodsDemo3 t1=new TestMethodsDemo3();
		Scanner sc=new Scanner (System.in);
 System.out.println("main method started");
 System.out.println("enter i value :");
 int a =sc.nextInt();
 System.out.println("eneter j value ");
 int b=sc.nextInt();
 t1.addition(a,b);
 t1.subtraction(a,b);
 sc.close();
// t1.subtraction(10,20);//int can convert long
// t1.multiplication(345,434);
//	}
	}
void addition (int a, int b) {
	System.out.println("in addition ");
	System.out.println(a+b);
	
}
void subtraction (long a, long b) {
	System.out.println("in subtraction");
	System.out.println(a-b);
	
}
void multiplication (int a, int b) {
 System.out.println("in multiplication");
	System.out.println(a*b);
	
}
void modulus(int a,int b) {
	System.out.println("in modulus");
	System.out.println(a%b);
	
}
void division (int a, int b) {
	System.out.println("in division");
	System.out.println(a/b);
	
}
	

}
