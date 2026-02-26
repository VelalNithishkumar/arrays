package com.operators;

// relational or comparisional operators == < <=  > >=  != 
//--->will give the boolean expression
//== Operators checks the content if the data is primitive
//== Operators checks the addresses of object type data

public class TestOpDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		int a = 10;
		int b = 15;
		int c = 20;
		int d = 10;

		boolean status = false;
		boolean flag = true;

		String s1 = new String("Nithish");// heap
		String s2 = new String("Nithish");// heap
		System.out.println(s1 == s2);// false

		// string literals
		String s3 = "java";
		String s4 = "java";
		System.out.println(s3 == s4);// true
		
		System.out.println(s1.equals(s2));
		System.out.println(s3.equalsIgnoreCase(s4));
		
		
		System.out.println("******************");
		System.out.println(!status);//true
		System.out.println(status==flag);//false
	     System.out.println("*********************");
		System.out.println(a == d);// true
		System.out.println(a == b);// false

		System.out.println(a < b);// true
		System.out.println(a > c);// false

		System.out.println("*********************");
		System.out.println(a <= d);// true
		System.out.println(a >= d);// true

		System.out.println(d >= b);// false
		System.out.println(a != d);// false
		System.out.println(a != c);// true

	}

}
