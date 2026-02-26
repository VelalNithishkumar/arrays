package com.javaintro;
import java.util.Scanner;
public class TestMethodsDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		TestMethodsDemo3 gg =new TestMethodsDemo3();
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter l value");
		int j=sc.nextInt();
		System.out.println("Enter k value");
		int k=sc.nextInt();
		gg.addition(j,k);
		gg.subtraction(j,k);
		sc.close();
	}

	void addition(int a, int b) {
		System.out.println("in addition");
		System.out.println(a + b);
	}

	void subtraction(int a, int b) {
System.out.println("in subtraction");
		System.out.println(b-a);

	}

}
