package com.javaintro;

public class Demo1 {
	static int a = 10;
	int b = 20;
	static {
		System.out.println("static variable:" + a);

	}
	{
		System.out.println("instance variable:" + b);
		Demo1 s1 = new Demo1();
	}

	public static void main(String[] args) {
		Demo1 s1 = new Demo1();

	}

}
