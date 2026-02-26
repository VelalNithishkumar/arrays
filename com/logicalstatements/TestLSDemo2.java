package com.logicalstatements;
import java.util.Scanner;
public class TestLSDemo2 {

	public static void main(String[] args) {
System.out.println("main method startedf6");
Scanner sc =new Scanner(System.in);
System.out.println("enter your age :");
int age =sc.nextInt();
if (age >18) {
	System.out.println("you are eligible to vote");
	System.out.println("you are eligible for driving");
}
	
	System.out.println("main method ended");


	}

}
