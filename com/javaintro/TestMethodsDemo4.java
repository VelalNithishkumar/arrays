package com.javaintro;

import java.util.Scanner;

public class TestMethodsDemo4 {
	static Scanner sc=new Scanner(System.in);

     void main(String[] args) {
System.out.println("main method started!!");
System.out.println("Total salary :"+(getEmployeeSalary()+getEmployeeBonus()));
//double sal=getEmployeeSalary();
//double bon=getEmployeeBonus();
//System.out.println("Total salary :"+( sal+ bon));
//	}
     }
double getEmployeeSalary() {
	
	Scanner sc =new Scanner(System.in);
	System.out.println("Enter salary:");
	double salary =sc.nextDouble();
	return salary;
}
double getEmployeeBonus() {
	Scanner sc =new Scanner (System.in);
	
	System.out.println("Enter employee Bonus");
	double bonus=sc.nextDouble();
	return bonus;
}

}
