package com.languagefundamentals.Methods;

import java.util.Scanner;
// with return type no arguments

public class TestMethodsDemo4 {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("main method started!!");
		
		TestMethodsDemo4 t = new TestMethodsDemo4();

//		double sal=t.getEmployeeSalary();
//		double bon=t.getEmployeeBonus();
////		int inc =t.incentives();
//		
//		System.out.println("Total salary:"+(sal+bon));
		
//with return type methods are able to print in system.out.println also
		System.out.println("total salary:"+(t.getEmployeeSalary()+t.getEmployeeBonus()));
	}

	double getEmployeeSalary() {
		System.out.println("enter salary:");
		double salary = sc.nextDouble();
		
		
		return salary;
	}
	
//	int incentives() {
//		System.out.println("enter incentives:");
//		int incentives=sc.nextInt();
//		return incentives;
//	}

	double getEmployeeBonus() {

		System.out.println("enter bonus:");
		double bonus = sc.nextDouble();
		return bonus;
	}

}
