package com.logicalstatements;
import java.util.Scanner;
public class TestLSDemo1 {

	public static void main(String[] args) {
System.out.println("main method started");
Scanner sc =new Scanner(System.in);
System.out.println("Enter a value:");
int a =sc.nextInt();
System.out.println("Enter b value:");
int b =sc.nextInt();

if(a<b) {
	System.out.println("a value is smaller than b value");
}else{
	System.out.println("a value is bigger than b value");
 
System.out.println("main method ended");
	}

}}
