package com.javaintro;
import java.util.Scanner;
public class MethodsPractice {
	static int r=10;
	static int z=20;
	static int v=r+z;

	public static void main(String[] args) {
System.out.println("main method started");
Scanner sc =new Scanner(System.in);
System.out.println("enter r value");
int r=sc.nextInt();

System.out.println("enter z value");
int z=sc.nextInt();
System.out.println("Value of v:");
int v=r+z;
System.out.println(v);
System.out.println("Enter your age :");
int age =sc.nextInt();
System.out.println("enter j value ");
int j=sc.nextInt();
System.out.println("enter k value");
int k =sc.nextInt();
System.out.println("enter c value");
int c=sc.nextInt();
System.out.println("enter d value");
int d =sc.nextInt();
System.out.println("enter first name ");
String p=sc.next();
System.out.println("enter second name");
String o=sc.next();
System.out.println("enter gender");
System.out.println();

MethodsPractice t1=new MethodsPractice();
t1.addition(j,k);
t1.subtraction(c,d);
t1.getname(p,o);
t1.getAge(age);
sc.close();
	}
void addition(int a,int b){
	System.out.println("in addition");
	System.out.println(a+b);
}
void getGender(char gen) {

	System.out.println("Users gender is :"+gen);
}
void getname(String p,String o) {
	System.out.println("Full name :");
	System.out.println(p+o);
	
	
}
void getAge(int age) {
	System.out.println("User age is :"+age);
	
	
}
void subtraction (int c,int d) {
	System.out.println("in subtraction");
System.out.println(c-d);
}
void multiplication(int e, int f) {
	System.out.println("in multiplication");
	System.out.println(e*f);
	
	
}
void division(int g, int h) {
	System.out.println("in division");
	System.out.println(g/h);
}
	}


