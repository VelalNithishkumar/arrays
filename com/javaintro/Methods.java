package com.javaintro;
import java.util.Scanner;

public class Methods {
	static int addition(int a,int b) {
		return a+b;
	}
	static int subtraction(int a,int b){
		return a-b;
	}
	static int multiplication(int a,int b) {
		return a*b;
		
	}

	public static void main(String[] args) {
Scanner sc =new Scanner (System.in);
System.out.println("enter first number:");
int num1=sc.nextInt();
System.out.println("enter second number :");
int num2 =sc.nextInt();
int sum=addition (num1,num2);
int diff=subtraction(num1,num2 );
int prod=multiplication(num1,num2);
System.out.println("Addition :"+sum);
System.out.println("Substraction:"+diff);
System.out.println("Multiplication:"+prod);
sc.close();
	}

}
